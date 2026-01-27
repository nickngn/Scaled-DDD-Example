package com.nickngn.hexa2.order.app.handler;

import com.nickngn.hexa2.core.result.Result;
import com.nickngn.hexa2.order.app.PlaceOrderHandler;
import com.nickngn.hexa2.order.domain.Order;
import com.nickngn.hexa2.order.helper.OrderMapper;
import com.nickngn.hexa2.order.out.db.OrderRepository;
import com.nickngn.hexa2.order.usecase.model.CheckoutCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CheckoutCommandHandler implements PlaceOrderHandler<CheckoutCommand> {

    private final OrderMapper orderMapper;
    private final OrderRepository orderRepository;
    private final com.nickngn.hexa2.order.out.port.InventoryPort inventoryPort;
    private final com.nickngn.hexa2.order.out.port.PaymentPort paymentPort;

    @Override
    public String getType() {
        return "CHECKOUT";
    }

    @Override
    @org.springframework.transaction.annotation.Transactional
    public Result<Boolean, String> handle(CheckoutCommand command) {
        try {
            Order order = orderMapper.toOrder(command);

            // 1. Calculate Total (since mapper ignores it)
            java.math.BigDecimal total = java.math.BigDecimal.ZERO;
            if (order.getItems() != null) {
                for (com.nickngn.hexa2.order.domain.OrderedItem item : order.getItems()) {
                    if (item.getUnitPrice() != null) {
                        total = total
                                .add(item.getUnitPrice().multiply(java.math.BigDecimal.valueOf(item.getQuantity())));
                    }
                }
            }
            order.setTotalAmount(total);

            // 2. Check and Decrease Stock
            if (order.getItems() != null) {
                for (com.nickngn.hexa2.order.domain.OrderedItem item : order.getItems()) {
                    Result<Boolean, String> stockCheck = inventoryPort.checkStock(item.getProductSku(),
                            item.getQuantity());
                    if (stockCheck.isErr() || !stockCheck.unwrap()) {
                        return Result.err("Out of stock for item: " + item.getProductSku());
                    }

                    Result<Boolean, String> decreaseResult = inventoryPort.decreaseStock(item.getProductSku(),
                            item.getQuantity());
                    if (decreaseResult.isErr()) {
                        throw new RuntimeException("Failed to decrease stock: " + decreaseResult.unwrapErr());
                    }
                }
            }

            // 3. Save Order (Pending)
            var entity = orderMapper.toEntity(order);
            entity = orderRepository.save(entity); // Entity now has ID

            // 4. Process Payment
            Result<Boolean, String> paymentResult = paymentPort.processPayment(
                    entity.getId(),
                    total,
                    command.getPaymentInfo() != null ? command.getPaymentInfo().getPaymentMethod() : "UNKNOWN");

            if (paymentResult.isErr()) {
                throw new RuntimeException("Payment failed: " + paymentResult.unwrapErr());
            }

            // 5. Update Order Status to Confirmed
            entity.setStatus(com.nickngn.hexa2.order.out.db.OrderEntity.OrderStatus.CONFIRMED);
            orderRepository.save(entity);

            return Result.ok(true);

        } catch (Exception e) {
            // Transaction rollback happens automatically for RuntimeExceptions
            // But we need to make sure we return Err to the caller (who might not be
            // transactional awareness if it's a Controller)
            // Wait, if we catch exception, we swallow it and Transaction might NOT rollback
            // if we just return Result.err!
            // To ensure rollback, we must rethrow or set rollback only.
            org.springframework.transaction.interceptor.TransactionAspectSupport.currentTransactionStatus()
                    .setRollbackOnly();
            return Result.err("Checkout failed: " + e.getMessage());
        }
    }
}

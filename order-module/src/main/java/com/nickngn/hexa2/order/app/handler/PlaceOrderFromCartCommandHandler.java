package com.nickngn.hexa2.order.app.handler;

import com.nickngn.hexa2.core.result.Result;
import com.nickngn.hexa2.order.app.PlaceOrderHandler;
import com.nickngn.hexa2.order.domain.Order;
import com.nickngn.hexa2.order.helper.OrderMapper;
import com.nickngn.hexa2.order.out.db.OrderRepository;
import com.nickngn.hexa2.order.usecase.model.PlaceOrderFromCartCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PlaceOrderFromCartCommandHandler implements PlaceOrderHandler<PlaceOrderFromCartCommand> {

    private final OrderMapper orderMapper;
    private final OrderRepository orderRepository;

    @Override
    public String getType() {
        return "FROM_CART";
    }

    @Override
    public Result<Boolean, String> handle(PlaceOrderFromCartCommand command) {
        try {
            Order order = orderMapper.toOrder(command);
            var entity = orderMapper.toEntity(order);
            orderRepository.save(entity);
            return Result.ok(true);
        } catch (Exception e) {
            return Result.err("Failed to place order from cart: " + e.getMessage());
        }
    }
}

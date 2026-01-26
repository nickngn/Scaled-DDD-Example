package com.nickngn.hexa2.order.helper;

import com.nickngn.hexa2.order.domain.Order;
import com.nickngn.hexa2.order.domain.OrderStatus;
import com.nickngn.hexa2.order.domain.OrderType;
import com.nickngn.hexa2.order.domain.OrderedItem;
import com.nickngn.hexa2.order.domain.PaymentDetails;
import com.nickngn.hexa2.order.domain.PickupDetails;
import com.nickngn.hexa2.order.domain.ShippingDetails;
import com.nickngn.hexa2.order.domain.SubscriptionDetails;
import com.nickngn.hexa2.order.out.db.ItemEntity;
import com.nickngn.hexa2.order.out.db.OrderEntity;
import com.nickngn.hexa2.order.out.db.PaymentDetailsEmbeddable;
import com.nickngn.hexa2.order.out.db.PickupDetailsEmbeddable;
import com.nickngn.hexa2.order.out.db.ShippingDetailsEmbeddable;
import com.nickngn.hexa2.order.out.db.SubscriptionDetailsEmbeddable;
import com.nickngn.hexa2.order.usecase.model.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    // Factory method for PlaceOrderCommand interface
    default Order toOrder(PlaceOrderCommand command) {
        if (command instanceof CheckoutCommand cmd) {
            return toOrder(cmd);
        } else if (command instanceof GuestCheckoutCommand cmd) {
            return toOrder(cmd);
        } else if (command instanceof QuickReorderCommand cmd) {
            return toOrder(cmd);
        } else if (command instanceof PlaceOrderFromCartCommand cmd) {
            return toOrder(cmd);
        } else if (command instanceof InStorePickupOrderCommand cmd) {
            return toOrder(cmd);
        } else if (command instanceof SubscriptionOrderCommand cmd) {
            return toOrder(cmd);
        }
        throw new IllegalArgumentException("Unknown PlaceOrderCommand type: " + command.getClass().getName());
    }

    // Command to Domain mappings

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "orderType", constant = "STANDARD")
    @Mapping(target = "status", constant = "PENDING")
    @Mapping(target = "shippingDetails", source = "shippingInfo")
    @Mapping(target = "paymentDetails", source = "paymentInfo")
    @Mapping(target = "pickupDetails", ignore = true)
    @Mapping(target = "subscriptionDetails", ignore = true)
    @Mapping(target = "previousOrderId", ignore = true)
    @Mapping(target = "cartId", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    @Mapping(target = "shippingCost", ignore = true)
    @Mapping(target = "taxAmount", ignore = true)
    @Mapping(target = "discountAmount", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Order toOrder(CheckoutCommand command);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "orderType", constant = "GUEST")
    @Mapping(target = "status", constant = "PENDING")
    @Mapping(target = "customerId", ignore = true)
    @Mapping(target = "shippingDetails", source = "shippingInfo")
    @Mapping(target = "paymentDetails", source = "paymentInfo")
    @Mapping(target = "pickupDetails", ignore = true)
    @Mapping(target = "subscriptionDetails", ignore = true)
    @Mapping(target = "previousOrderId", ignore = true)
    @Mapping(target = "cartId", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    @Mapping(target = "shippingCost", ignore = true)
    @Mapping(target = "taxAmount", ignore = true)
    @Mapping(target = "discountAmount", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Order toOrder(GuestCheckoutCommand command);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "orderType", constant = "REORDER")
    @Mapping(target = "status", constant = "PENDING")
    @Mapping(target = "items", ignore = true)
    @Mapping(target = "shippingDetails", source = "overrideShippingInfo")
    @Mapping(target = "paymentDetails", source = "overridePaymentInfo")
    @Mapping(target = "pickupDetails", ignore = true)
    @Mapping(target = "subscriptionDetails", ignore = true)
    @Mapping(target = "cartId", ignore = true)
    @Mapping(target = "couponCode", ignore = true)
    @Mapping(target = "orderNotes", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    @Mapping(target = "shippingCost", ignore = true)
    @Mapping(target = "taxAmount", ignore = true)
    @Mapping(target = "discountAmount", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Order toOrder(QuickReorderCommand command);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "orderType", constant = "STANDARD")
    @Mapping(target = "status", constant = "PENDING")
    @Mapping(target = "items", ignore = true)
    @Mapping(target = "shippingDetails", source = "shippingInfo")
    @Mapping(target = "paymentDetails", source = "paymentInfo")
    @Mapping(target = "pickupDetails", ignore = true)
    @Mapping(target = "subscriptionDetails", ignore = true)
    @Mapping(target = "previousOrderId", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    @Mapping(target = "shippingCost", ignore = true)
    @Mapping(target = "taxAmount", ignore = true)
    @Mapping(target = "discountAmount", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Order toOrder(PlaceOrderFromCartCommand command);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "orderType", constant = "IN_STORE_PICKUP")
    @Mapping(target = "status", constant = "PENDING")
    @Mapping(target = "shippingDetails", ignore = true)
    @Mapping(target = "paymentDetails", source = "paymentInfo")
    @Mapping(target = "pickupDetails", source = "command", qualifiedByName = "toPickupDetails")
    @Mapping(target = "subscriptionDetails", ignore = true)
    @Mapping(target = "previousOrderId", ignore = true)
    @Mapping(target = "cartId", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    @Mapping(target = "shippingCost", ignore = true)
    @Mapping(target = "taxAmount", ignore = true)
    @Mapping(target = "discountAmount", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Order toOrder(InStorePickupOrderCommand command);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "orderType", constant = "SUBSCRIPTION")
    @Mapping(target = "status", constant = "PENDING")
    @Mapping(target = "shippingDetails", source = "shippingInfo")
    @Mapping(target = "paymentDetails", source = "paymentInfo")
    @Mapping(target = "pickupDetails", ignore = true)
    @Mapping(target = "subscriptionDetails", source = "command", qualifiedByName = "toSubscriptionDetails")
    @Mapping(target = "previousOrderId", ignore = true)
    @Mapping(target = "cartId", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    @Mapping(target = "shippingCost", ignore = true)
    @Mapping(target = "taxAmount", ignore = true)
    @Mapping(target = "discountAmount", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Order toOrder(SubscriptionOrderCommand command);

    // Named mapping methods for complex objects

    @Named("toPickupDetails")
    default PickupDetails toPickupDetails(InStorePickupOrderCommand command) {
        return PickupDetails.builder()
                .storeId(command.getStoreId())
                .preferredPickupTime(command.getPreferredPickupTime())
                .pickupPersonName(command.getPickupPersonName())
                .pickupPersonPhone(command.getPickupPersonPhone())
                .build();
    }

    @Named("toSubscriptionDetails")
    default SubscriptionDetails toSubscriptionDetails(SubscriptionOrderCommand command) {
        return SubscriptionDetails.builder()
                .frequency(mapSubscriptionFrequency(command.getFrequency()))
                .startDate(command.getStartDate())
                .endDate(command.getEndDate())
                .maxOccurrences(command.getMaxOccurrences())
                .currentOccurrence(0)
                .build();
    }

    // Info to Details mappings

    ShippingDetails toShippingDetails(ShippingInfo shippingInfo);

    @Mapping(target = "paymentReference", ignore = true)
    PaymentDetails toPaymentDetails(PaymentInfo paymentInfo);

    // Item mappings

    OrderedItem toOrderedItem(OrderedItemCommand command);

    List<OrderedItem> toOrderedItems(List<OrderedItemCommand> commands);

    // Domain to Entity mappings

    @Mapping(target = "orderType", source = "orderType", qualifiedByName = "mapOrderTypeToEntity")
    @Mapping(target = "status", source = "status", qualifiedByName = "mapOrderStatusToEntity")
    @Mapping(target = "shippingDetails", source = "shippingDetails", qualifiedByName = "mapShippingToEmbeddable")
    @Mapping(target = "paymentDetails", source = "paymentDetails", qualifiedByName = "mapPaymentToEmbeddable")
    @Mapping(target = "pickupDetails", source = "pickupDetails", qualifiedByName = "mapPickupToEmbeddable")
    @Mapping(target = "subscriptionDetails", source = "subscriptionDetails", qualifiedByName = "mapSubscriptionToEmbeddable")
    OrderEntity toEntity(Order order);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "orderId", ignore = true)
    ItemEntity toItemEntity(OrderedItem item);

    List<ItemEntity> toItemEntities(List<OrderedItem> items);

    // Entity to Domain mappings

    @Mapping(target = "orderType", source = "orderType", qualifiedByName = "mapOrderTypeToDomain")
    @Mapping(target = "status", source = "status", qualifiedByName = "mapOrderStatusToDomain")
    @Mapping(target = "shippingDetails", source = "shippingDetails", qualifiedByName = "mapShippingToDomain")
    @Mapping(target = "paymentDetails", source = "paymentDetails", qualifiedByName = "mapPaymentToDomain")
    @Mapping(target = "pickupDetails", source = "pickupDetails", qualifiedByName = "mapPickupToDomain")
    @Mapping(target = "subscriptionDetails", source = "subscriptionDetails", qualifiedByName = "mapSubscriptionToDomain")
    Order toDomain(OrderEntity entity);

    OrderedItem toOrderedItem(ItemEntity entity);

    List<OrderedItem> toOrderedItemsFromEntities(List<ItemEntity> entities);

    // Enum mappings

    default SubscriptionDetails.SubscriptionFrequency mapSubscriptionFrequency(
            SubscriptionOrderCommand.SubscriptionFrequency frequency) {
        if (frequency == null) return null;
        return SubscriptionDetails.SubscriptionFrequency.valueOf(frequency.name());
    }

    @Named("mapOrderTypeToEntity")
    default OrderEntity.OrderType mapOrderTypeToEntity(OrderType orderType) {
        if (orderType == null) return null;
        return OrderEntity.OrderType.valueOf(orderType.name());
    }

    @Named("mapOrderTypeToDomain")
    default OrderType mapOrderTypeToDomain(OrderEntity.OrderType orderType) {
        if (orderType == null) return null;
        return OrderType.valueOf(orderType.name());
    }

    @Named("mapOrderStatusToEntity")
    default OrderEntity.OrderStatus mapOrderStatusToEntity(OrderStatus status) {
        if (status == null) return null;
        return OrderEntity.OrderStatus.valueOf(status.name());
    }

    @Named("mapOrderStatusToDomain")
    default OrderStatus mapOrderStatusToDomain(OrderEntity.OrderStatus status) {
        if (status == null) return null;
        return OrderStatus.valueOf(status.name());
    }

    // Embeddable mappings

    @Named("mapShippingToEmbeddable")
    ShippingDetailsEmbeddable mapShippingToEmbeddable(ShippingDetails details);

    @Named("mapShippingToDomain")
    ShippingDetails mapShippingToDomain(ShippingDetailsEmbeddable embeddable);

    @Named("mapPaymentToEmbeddable")
    PaymentDetailsEmbeddable mapPaymentToEmbeddable(PaymentDetails details);

    @Named("mapPaymentToDomain")
    PaymentDetails mapPaymentToDomain(PaymentDetailsEmbeddable embeddable);

    @Named("mapPickupToEmbeddable")
    PickupDetailsEmbeddable mapPickupToEmbeddable(PickupDetails details);

    @Named("mapPickupToDomain")
    PickupDetails mapPickupToDomain(PickupDetailsEmbeddable embeddable);

    @Named("mapSubscriptionToEmbeddable")
    default SubscriptionDetailsEmbeddable mapSubscriptionToEmbeddable(SubscriptionDetails details) {
        if (details == null) return null;
        return SubscriptionDetailsEmbeddable.builder()
                .frequency(details.getFrequency() != null
                        ? SubscriptionDetailsEmbeddable.SubscriptionFrequency.valueOf(details.getFrequency().name())
                        : null)
                .startDate(details.getStartDate())
                .endDate(details.getEndDate())
                .maxOccurrences(details.getMaxOccurrences())
                .currentOccurrence(details.getCurrentOccurrence())
                .build();
    }

    @Named("mapSubscriptionToDomain")
    default SubscriptionDetails mapSubscriptionToDomain(SubscriptionDetailsEmbeddable embeddable) {
        if (embeddable == null) return null;
        return SubscriptionDetails.builder()
                .frequency(embeddable.getFrequency() != null
                        ? SubscriptionDetails.SubscriptionFrequency.valueOf(embeddable.getFrequency().name())
                        : null)
                .startDate(embeddable.getStartDate())
                .endDate(embeddable.getEndDate())
                .maxOccurrences(embeddable.getMaxOccurrences())
                .currentOccurrence(embeddable.getCurrentOccurrence())
                .build();
    }
}

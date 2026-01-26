package com.nickngn.hexa2.order.usecase.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderedItemCommand extends PlaceOrderCommand {
    private String productId;
    private String productName;
    private String productSku;
    private int quantity;
    private BigDecimal unitPrice;
}

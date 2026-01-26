package com.nickngn.hexa2.order.usecase;

import com.nickngn.hexa2.core.result.Result;
import com.nickngn.hexa2.order.usecase.model.PlaceOrderCommand;

public interface PlaceOrderUseCase {

    Result<Boolean, String> placeOrder(PlaceOrderCommand command);

}

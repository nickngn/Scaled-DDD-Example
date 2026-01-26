package com.nickngn.hexa2.order.in.event;

import com.nickngn.hexa2.core.result.Err;
import com.nickngn.hexa2.core.result.Result;
import com.nickngn.hexa2.order.usecase.PlaceOrderUseCase;
import com.nickngn.hexa2.order.usecase.model.PlaceOrderCommand;

public class PlaceOrderEventListener implements PlaceOrderUseCase {

    @Override
    public Result<Boolean, String> placeOrder(PlaceOrderCommand command) {
        return new Err<>("Not implemented");
    }

}

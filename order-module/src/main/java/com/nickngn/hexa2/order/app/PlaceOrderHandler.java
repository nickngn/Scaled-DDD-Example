package com.nickngn.hexa2.order.app;

import com.nickngn.hexa2.core.result.Result;
import com.nickngn.hexa2.order.usecase.model.PlaceOrderCommand;

public interface PlaceOrderHandler<T extends PlaceOrderCommand> {

    String getType();

    Result<Boolean, String> handle(T input);

}

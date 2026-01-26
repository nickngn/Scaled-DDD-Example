package com.nickngn.hexa2.order.app;

import com.nickngn.hexa2.core.result.Result;
import com.nickngn.hexa2.order.usecase.PlaceOrderUseCase;
import com.nickngn.hexa2.order.usecase.model.PlaceOrderCommand;
import org.springframework.stereotype.Service;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PlaceOrderService implements PlaceOrderUseCase {

    private final Map<Class<?>, PlaceOrderHandler<PlaceOrderCommand>> placeOrderHandlers = new HashMap<>();

    public PlaceOrderService(List<PlaceOrderHandler<PlaceOrderCommand>> handlers) {
        handlers.forEach(handler -> {
            // Extract generic type from handler
            Type type = ((ParameterizedType) handler.getClass()
                    .getGenericInterfaces()[0]).getActualTypeArguments()[0];
            placeOrderHandlers.put((Class<?>) type, handler);
        });
    }

    @Override
    public Result<Boolean, String> placeOrder(PlaceOrderCommand command) {
        return placeOrderHandlers.get(command.getClass()).handle(command);
    }

}

package com.nickngn.hexa2.order.in.rest;

import com.nickngn.hexa2.order.usecase.model.PlaceOrderCommand;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
public class PlaceOrderRestController {

    @PostMapping("/place-order")
    public void placeOrder(PlaceOrderCommand command) {

    }

}

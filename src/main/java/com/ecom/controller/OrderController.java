package com.ecom.controller;

import com.ecom.payload.OrderDto;
import com.ecom.payload.requirementsForOrderPlacingDto;
import com.ecom.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class OrderController
{
    @Autowired
    private OrderService orderservice;

    @PostMapping("/order/users/payments/{paymentMethod}")
    public ResponseEntity<OrderDto> placeOrder(@PathVariable String paymentMethod ,
                                               @RequestBody requirementsForOrderPlacingDto requirmentsdto)
    {

        OrderDto orderdto = orderservice.placeorder(requirmentsdto);

        return new ResponseEntity<>(orderdto , HttpStatus.CREATED);
    }
}

package com.ecom.service;

import com.ecom.payload.OrderDto;
import com.ecom.payload.requirementsForOrderPlacingDto;

public interface OrderService
{
    //public OrderDto placeorder(String paymentMethod, String pgName, String pgPaymentId, String pgStatus, String pgResponseMessage);

    public OrderDto placeorder( requirementsForOrderPlacingDto requirmentsdto);
}

package com.example.SpringBootCoreDemo;

import org.springframework.stereotype.Component;

@Component
public class OrderService {
    private PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void placeOrder()
    {
        paymentService.Pay();
        System.out.println("Order Placed");
    }
}

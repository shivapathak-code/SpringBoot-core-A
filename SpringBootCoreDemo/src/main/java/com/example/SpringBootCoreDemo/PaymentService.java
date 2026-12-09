package com.example.SpringBootCoreDemo;

import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    public void Pay()
    {
        System.out.println("Payment Done");
    }
}

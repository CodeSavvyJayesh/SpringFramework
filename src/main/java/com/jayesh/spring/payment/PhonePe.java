package com.jayesh.spring.payment;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
 // lazy initialization is done
public class PhonePe implements PaymentService{
    @Override
    public void pay(){
        System.out.println("Payment via phonepe");
    }
}

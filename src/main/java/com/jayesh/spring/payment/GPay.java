package com.jayesh.spring.payment;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class GPay implements PaymentService{
    public GPay()
    { System.out.println("Gpay bean created ");
    }
    public void pay(){
         System.out.println("Payment via Gpay");
    }

}

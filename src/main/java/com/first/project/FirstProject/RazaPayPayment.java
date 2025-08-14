package com.first.project.FirstProject;

import org.springframework.stereotype.Component;

@Component
public class RazaPayPayment {
    public String pay(){
        String payment = "RazarPay Payment";
        System.out.println(payment);
        return payment;
    }
}

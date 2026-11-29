package com.module1.module1;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PaymentService {
    public void Pay(){
        System.out.println("Payment Done");
    }

    @PostConstruct
    public void AfterBeanCreated(){
        System.out.println("Payment method is ready to be injected.");
    }

    @PreDestroy
    public void BeforeBeanDestroyed(){
        System.out.println("Payment Done and this bean is being Destroyed.");
    }

}

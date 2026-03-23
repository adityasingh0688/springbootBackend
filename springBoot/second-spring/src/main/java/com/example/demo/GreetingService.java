package com.example.demo;

import org.springframework.stereotype.Component;

//@Component("myBean")
@Component
public class GreetingService {
    public void sayHello(String name) {
        System.out.println("Hello From Spring");
    }
}

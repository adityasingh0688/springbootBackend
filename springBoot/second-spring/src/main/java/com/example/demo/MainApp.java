package com.example.demo;

import com.example.LooseCoupling.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp{
    public static void main(String[] args) {
//        ApplicationContext context=new ClassPathXmlApplicationContext("applicationBeanContext.xml");
        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);

//        GreetingService greetingService= (GreetingService) context.getBean("myBean");
        GreetingService greetingService= context.getBean(GreetingService.class);
        greetingService.sayHello("Spring");

//        UserService userService= (UserService) context.getBean("UserServiceEmail");
//         UserService userService= context.getBean(UserService.class);
//        userService.notifyuser("Dear Sir/Madam");

//        UserService userService1= (UserService) context.getBean("UserServiceSMS");
          UserService userService1= context.getBean(UserService.class);
        userService1.notifyuser("Good Morning");
    }
}

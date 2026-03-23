package com.example.LooseCoupling;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

//@Component("UserServiceSMS")
@Component
public class UserService {
    private NotificationService notificationService;

    public UserService() {
    }
// if there is only one constructor then we can omit the @Autowired annotation as Spring will automatically use it for dependency injection. However, if there are multiple constructors, we need to specify which one should be used for injection using the @Autowired annotation.
//    @Autowired
//    public UserService(NotificationService notificationService) {
//        this.notificationService=notificationService;
//    }

//     in Qualifier, bean name is passed to specify which bean should be injected when there are multiple beans of the same type.
//        In this case, it indicates that the "emailNotificationService" bean should be injected into the UserService constructor.
//    becauswe there are two implementations of NotificationService (EmailNotificationService and SMSNotificationService),
//    we need to use @Qualifier to specify which one we want to inject. In this case,
//    we are injecting the EmailNotificationService by using @Qualifier("emailNotificationService").
//    we can also use @Primary annotation on the EmailNotificationService class to make it the default bean to be injected when there are multiple beans of the same type.
@Autowired
    public UserService ( @Qualifier("emailNotificationService") NotificationService notificationService) {
        this.notificationService=notificationService;
    }

    public void notifyuser(String message) {
        notificationService.send("Notification Hello " + message);
    }

    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
}

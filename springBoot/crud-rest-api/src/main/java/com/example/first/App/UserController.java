package com.example.first.App;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    @GetMapping("/useras")
    public String reply(){
        return "HI THIS IS SUSHANT SINGH RAJPUT";
    }
}

package com.priyanshi.LearningSpringBootSessionScope.Entity;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class User {

    public User(){
        System.out.println("User Initilaization");
    }


    @PostConstruct
    public void init(){
        System.out.println("user Object hashCode: "+this.hashCode());
    }
}

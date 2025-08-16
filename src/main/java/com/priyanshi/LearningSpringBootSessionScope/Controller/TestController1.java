package com.priyanshi.LearningSpringBootSessionScope.Controller;

import com.priyanshi.LearningSpringBootSessionScope.Entity.User;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@Scope("session")
@RequestMapping(value="/api")
public class TestController1 {


    @Autowired
    User user;


    public TestController1(){
        System.out.println("TestController1 instance Initialization");
    }


    @PostConstruct
    public void init(){

        System.out.println("TestController1 object hascode:" +this.hashCode() +"user object hashcode: "+user.hashCode());


    }


    @GetMapping(path="/fetchUserScopeSession")
    public ResponseEntity<String> getUserDetails(){
        System.out.println("fetchUserScope Api Invoked");
        return ResponseEntity.status(HttpStatus.OK).body("");
    }

    @GetMapping(path="/logout")
    public ResponseEntity<String> getUserDetails(HttpServletRequest request){
        System.out.println("end of teh Session");
        HttpSession session=request.getSession();
        session.invalidate();
        return ResponseEntity.status(HttpStatus.OK).body("");
    }
}

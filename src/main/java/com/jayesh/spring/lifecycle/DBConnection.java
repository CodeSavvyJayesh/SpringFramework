package com.jayesh.spring.lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

import java.sql.SQLOutput;

@Component
public class DBConnection {
    public DBConnection(){
        System.out.println("The Constructor is called ");
    }
    @PostConstruct
    public void init(){
         System.out.println("The postConstruct is called ");
    }

    public void connection(){
         System.out.println("The connection is established ");
    }

    @PreDestroy
    public void destroy(){
        System.out.println("The PreDestroy is called ");
    }


}

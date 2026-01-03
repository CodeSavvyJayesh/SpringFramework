package com.jayesh.spring;

import com.jayesh.spring.lifecycle.DBConnection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBasicDemoApplication implements CommandLineRunner {

    @Autowired
    private DBConnection dbConnection;

    public static void main(String[] args) {
        SpringApplication.run(SpringBasicDemoApplication.class, args);
    }

    @Override
    public void run(String... args) {
         dbConnection.connection();
    }
}
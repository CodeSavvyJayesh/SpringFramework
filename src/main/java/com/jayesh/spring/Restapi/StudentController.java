package com.jayesh.spring.Restapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

import java.util.Arrays;

@RestController
public class StudentController {

    @GetMapping("/students")
    public List<Student> studentList (){
        return Arrays.asList(
                new Student(1,"Jayesh ","Java"),
                new Student(2,"Lokesh","C++"));

    }
}



package com.jayesh.spring.Restapi;

import java.util.Arrays;
import java.util.List;

import com.jayesh.spring.SpringBasicDemoApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.Arrays;

@RestController
public class CourseController {
        @RequestMapping("/courses")
         public List<Course> retrieveAllCourse(){
              return Arrays.asList(
                      new Course(1,"Learn AWS","in28minutes"),
                      new Course(2,"Learn DevOps","in28minutes"));

         }

}

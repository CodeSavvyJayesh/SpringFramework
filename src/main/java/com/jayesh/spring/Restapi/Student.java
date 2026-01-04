package com.jayesh.spring.Restapi;

public class Student {
    private int id;
    private String name;
    private String course;

    public Student(int id, String name,String course)
    {
         super();
         this.id = id;
         this.name = name;
         this.course = course;
    }
    // you have to writer getters
    public int getId(){
         return id;

    }
    public String getName(){
        return name;
    }
    public String getCourse(){
         return course;
    }
    public String toString(){
        return "Course [id=" + id + ", name=" + name + ", course=" + course + "]";
    }

}

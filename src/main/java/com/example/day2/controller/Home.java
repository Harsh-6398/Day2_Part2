package com.example.day2.controller;

import com.example.day2.model.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class Home {
    @GetMapping("/")
        public ArrayList<StudentModel> getStudent(){
        ArrayList<StudentModel> li=new ArrayList<>();


        li.add(new StudentModel(1, "Harsh", "harsh@gmail.com"));
        li.add(new StudentModel(2, "Amit", "amit@gmail.com"));
        li.add(new StudentModel(3, "Rahul", "rahul@gmail.com"));
        li.add(new StudentModel(4, "Basant", "basant@gmail.com"));
        li.add(new StudentModel(5, "Rudra", "Rudra@gmail.com"));

        return li;

    }

}

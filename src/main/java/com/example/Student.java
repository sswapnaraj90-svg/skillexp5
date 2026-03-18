package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

	private long id = 2400031646L;
	private String name = "Sainy Swapna Raj";
    private String gender = "Female";

    @Autowired
    private Certification certification;

    public Student() {}

    public void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println(certification);
    }
}
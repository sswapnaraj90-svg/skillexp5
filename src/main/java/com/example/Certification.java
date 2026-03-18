package com.example;

import org.springframework.stereotype.Component;

@Component
public class Certification {

	private long id = 2400031646L;
	private String courseName = "Full Stack";
	private String dateOfCompletion = "2026";

    public Certification() {}

    public String toString() {
    	return "Certification [id=" + id + ", courseName=" + courseName + 
    		       ", dateOfCompletion=" + dateOfCompletion + "]";
    }
}
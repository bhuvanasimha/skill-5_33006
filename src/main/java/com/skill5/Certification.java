package com.skill5;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id;
    private String name;
    private String dateOfCompletion;

    public Certification() {
        id = 101;
        name = "Java Full Stack";
        dateOfCompletion = "2026";
    }

    public String toString() {
        return id + " " + name + " " + dateOfCompletion;
    }
}
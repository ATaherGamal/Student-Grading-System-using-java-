package com.mycompany.studentgradingsystem;

import java.io.Serializable;

public class Course implements Serializable {
    private String code;
    private String name;
    private int credits;

    public Course(String code, String name, int credits) {
        this.code = code;
        this.name = name;
        this.credits = credits;
    }

    // Getters
    public String getCode() { return code; }
    public String getName() { return name; }
    public int getCredits() { return credits; }
}

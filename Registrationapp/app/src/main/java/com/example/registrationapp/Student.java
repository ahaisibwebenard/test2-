package com.example.registrationapp;

/**
 * Model class representing a Student.
 */
public class Student {
    private String name;
    private int age;
    private String classLevel;
    private String parentContact;

    public Student(String name, int age, String classLevel, String parentContact) {
        this.name = name;
        this.age = age;
        this.classLevel = classLevel;
        this.parentContact = parentContact;
    }

    // Getters and setters (optional for this simple task, but good practice in MVC)
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getClassLevel() { return classLevel; }
    public void setClassLevel(String classLevel) { this.classLevel = classLevel; }

    public String getParentContact() { return parentContact; }
    public void setParentContact(String parentContact) { this.parentContact = parentContact; }
}

package com.example.courseslist;

public class Course {

    private String courseName;
    private String lessons;
    private int imageResource;
    private String description;

    public Course(String courseName, String lessons,
                  int imageResource, String description) {

        this.courseName = courseName;
        this.lessons = lessons;
        this.imageResource = imageResource;
        this.description = description;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getLessons() {
        return lessons;
    }

    public int getImageResource() {
        return imageResource;
    }

    public String getDescription() {
        return description;
    }
}
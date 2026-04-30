package com.example.lab4_syakir;

public class Course {
    String courseId;

    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public Course(String courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }

    String courseName;

    public Course(){

    }
}

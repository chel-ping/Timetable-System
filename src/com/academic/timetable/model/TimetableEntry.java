package com.academic.timetable.model;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class TimetableEntry {

    // Attributes
    private Course course;
    private Lecturer lecturer;
    private Classroom classroom;

    private DayOfWeek day;
    private LocalTime startTime;
    private LocalTime endTime;

    private String studentLevel;
    private String studentGroup;

    // Constructor
    public TimetableEntry(
        Course course,
        Lecturer lecturer,
        Classroom classroom,
        DayOfWeek day,
        LocalTime startTime,
        LocalTime endTime,
        String studentLevel,
        String studentGroup
    ) {

        this.course = course;
        this.lecturer = lecturer;
        this.classroom = classroom;
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
        this.studentLevel = studentLevel;
        this.studentGroup = studentGroup;
    }

    // Getters
    public Course getCourse() {
        return course;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public DayOfWeek getDay() {
        return day;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public String getStudentLevel() {
        return studentLevel;
    }

    public String getStudentGroup() {
        return studentGroup;
    }

    // Setters
    public void setCourse(Course course) {
        this.course = course;
    }

    public void setLecturer(Lecturer lecturer) {
        this.lecturer = lecturer;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    public void setDay(DayOfWeek day) {
        this.day = day;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public void setStudentLevel(String studentLevel) {
        this.studentLevel = studentLevel;
    }

    public void setStudentGroup(String studentGroup) {
        this.studentGroup = studentGroup;
    }
}
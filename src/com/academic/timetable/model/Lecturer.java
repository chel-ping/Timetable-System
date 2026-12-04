package com.academic.timetable.model;

public class Lecturer {

    
    private String lecturerID;
    private String lecturerName;
    private String department;

    
    public Lecturer(String lecturerID, String lecturerName, String department) {
        this.lecturerID = lecturerID;
        this.lecturerName = lecturerName;
        this.department = department;
    }


    public String getLecturerID() {
        return lecturerID;
    }

    public String getLecturerName() {
        return lecturerName;
    }

    public String getDepartment() {
        return department;
    }


    public void setLecturerID(String lecturerID) {
        this.lecturerID = lecturerID;
    }

    public void setLecturerName(String lecturerName) {
        this.lecturerName = lecturerName;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
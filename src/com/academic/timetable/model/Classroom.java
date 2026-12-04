package com.academic.timetable.model;

private String classroomID;
    private String building;
    private int capacity;

    // Constructor
    public Classroom(String classroomID, String building, int capacity) {
        this.classroomID = classroomID;
        this.building = building;
        this.capacity = capacity;
    }

    // Getters
    public String getClassroomID() {
        return classroomID;
    }

    public String getBuilding() {
        return building;
    }

    public int getCapacity() {
        return capacity;
    }

    // Setters
    public void setClassroomID(String classroomID) {
        this.classroomID = classroomID;
    }

    public void setBuilding(String building) {
        this.building = building;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}
package com.session12ex02.model;

public class Course {
    private Long id;
    private String courseName;
    private String instructor;
    private Integer durationHours;
    private Double fee;

    public Course() {
    }

    public Course(Long id, String courseName, String instructor, Integer durationHours, Double fee) {
        this.id = id;
        this.courseName = courseName;
        this.instructor = instructor;
        this.durationHours = durationHours;
        this.fee = fee;
    }

    public Long getId() {
        return id;
    }

    public Course setId(Long id) {
        this.id = id;
        return this;
    }

    public String getCourseName() {
        return courseName;
    }

    public Course setCourseName(String courseName) {
        this.courseName = courseName;
        return this;
    }

    public String getInstructor() {
        return instructor;
    }

    public Course setInstructor(String instructor) {
        this.instructor = instructor;
        return this;
    }

    public Integer getDurationHours() {
        return durationHours;
    }

    public Course setDurationHours(Integer durationHours) {
        this.durationHours = durationHours;
        return this;
    }

    public Double getFee() {
        return fee;
    }

    public Course setFee(Double fee) {
        this.fee = fee;
        return this;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", courseName='" + courseName + '\'' +
                ", instructor='" + instructor + '\'' +
                ", durationHours=" + durationHours +
                ", fee=" + fee +
                '}';
    }
}

package com.student.core;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    @GeneratedValue
    private Long id;
    private String firstName;
    private String surname;
    private String dept;
    private Double fees;

    public Student() {}

    public Student(String firstName, String surname, String dept, Double fees) {
        this.firstName = firstName;
        this.surname = surname;
        this.dept = dept;
        this.fees = fees;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getDept() { return dept; }
    public void setDept(String dept) { this.dept = dept; }
    public Double getFees() { return fees; }
    public void setFees(Double fees) { this.fees = fees; }
}
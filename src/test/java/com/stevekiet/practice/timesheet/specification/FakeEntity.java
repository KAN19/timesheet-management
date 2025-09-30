package com.stevekiet.practice.timesheet.specification;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class FakeEntity {
    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private int age;
    private LocalDate createdDate;

    public FakeEntity() {}

    public FakeEntity(String name, int age, LocalDate createdDate) {
        this.name = name;
        this.age = age;
        this.createdDate = createdDate;
    }

    // Getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }
}

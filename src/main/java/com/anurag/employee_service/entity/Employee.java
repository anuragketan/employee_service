package com.anurag.employee_service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
//The table which you have in DB, This class will be mapped to that table
@Getter
@Setter
//Instead of generating getter setter manually, use lombok's annotation
@Table(name = "employee")
//This is the name of the table in DB, if you don't specify it, it will take the class name as table name by default
public class Employee{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable = false)
    private String name;
    @Column(unique = true, nullable = false)
    private String email;
    @Column(unique = true)
    private long employee_code;
}

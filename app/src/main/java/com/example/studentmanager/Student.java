package com.example.studentmanager;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "students")
public class Student {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String studentId;
    public String name;
    public String email;
    public String phone;
    public int age;
    public String department;

    public Student(String studentId, String name, String email,
                   String phone, int age, String department) {

        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.age = age;
        this.department = department;
    }
}
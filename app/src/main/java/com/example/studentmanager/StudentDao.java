package com.example.studentmanager;   // اسم الحزمة

import androidx.room.Dao;            // لاستعمال @Dao
import androidx.room.Insert;         // لاستعمال @Insert
import androidx.room.Query;          // لاستعمال @Query

import java.util.List;               // لاستعمال List

@Dao                                 // هذا الملف مسؤول عن التعامل مع قاعدة البيانات
public interface StudentDao {

    @Insert                          // إضافة طالب جديد
    void insertStudent(Student student);

    @Query("SELECT * FROM students") // جلب جميع الطلاب من الجدول
    List<Student> getAllStudents();

    @Query("DELETE FROM students")   // حذف جميع الطلاب
    void deleteAll();
}
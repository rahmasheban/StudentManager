package com.example.studentmanager;   // اسم الحزمة

import androidx.room.Database;        // لاستعمال @Database
import androidx.room.RoomDatabase;    // الأب الأساسي لقواعد البيانات

@Database(
        entities = {Student.class},   // الجدول الموجود في قاعدة البيانات
        version = 2,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    public abstract StudentDao studentDao();
    // ربط قاعدة البيانات مع StudentDao
}
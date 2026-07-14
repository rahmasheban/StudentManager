package com.example.studentmanager;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import java.util.List;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    EditText etStudentId, etName, etEmail, etPhone, etAge;
    Spinner spDepartment; // حقول الإدخال
    Button btnSave, btnDisplay, btnDelete, btnAbout; // الأزرار
    TextView tvDisplay; // مكان عرض البيانات

    AppDatabase db; // قاعدة البيانات
    StudentDao studentDao; // أوامر قاعدة البيانات

    Button btnChoosePhoto;
    ImageView imgStudent;
    int currentImage = 0;
    int selectedImage = R.drawable.boy;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ربط العناصر مع XML
        etName = findViewById(R.id.etName);
        btnChoosePhoto = findViewById(R.id.btnChoosePhoto);
        imgStudent = findViewById(R.id.imgStudent);
        btnChoosePhoto.setOnClickListener(v -> {

            int[] images = {
                    R.drawable.boy,
                    R.drawable.girle,
                    R.drawable.girle2,
                    R.drawable.student2
            };

            selectedImage = images[currentImage];
            imgStudent.setImageResource(selectedImage);

            currentImage++;

            if (currentImage >= images.length) {
                currentImage = 0;
            }
        });
        etAge = findViewById(R.id.etAge);

        etStudentId = findViewById(R.id.etStudentId);
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etAge = findViewById(R.id.etAge);
        spDepartment = findViewById(R.id.spDepartment);
        String[] departments = {
                "Computer Science",
                "Software Engineering",
                "Information Systems",
                "Cyber Security"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                departments
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spDepartment.setAdapter(adapter);

        btnSave = findViewById(R.id.btnSave);
        btnDisplay = findViewById(R.id.btnDisplay);
        btnDelete = findViewById(R.id.btnDelete);
        btnAbout = findViewById(R.id.btnAbout);


        tvDisplay = findViewById(R.id.tvDisplay);
        imgStudent = findViewById(R.id.imgStudent);
        btnChoosePhoto = findViewById(R.id.btnChoosePhoto);


        // إنشاء قاعدة البيانات
        db = Room.databaseBuilder(
                        getApplicationContext(),
                        AppDatabase.class,
                        "student_database"
                ).fallbackToDestructiveMigration()
                .build();

        studentDao = db.studentDao();

        // زر الحفظ
        btnSave.setOnClickListener(v -> saveStudent());

        // زر العرض
        btnDisplay.setOnClickListener(v -> displayStudents());

        // زر الحذف
        btnDelete.setOnClickListener(v -> deleteAllStudents());

        btnAbout.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);

        });
    }

    private void saveStudent() {

        String studentId = etStudentId.getText().toString();
        String name = etName.getText().toString();
        String email = etEmail.getText().toString();
        String phone = etPhone.getText().toString();
        String ageText = etAge.getText().toString();
        String department = spDepartment.getSelectedItem().toString();
        if (studentId.isEmpty() || name.isEmpty() ||
                email.isEmpty() || phone.isEmpty() ||
                ageText.isEmpty() || department.isEmpty()) {

            tvDisplay.setText("Please fill all fields");
            return;
        }

        int age = Integer.parseInt(ageText);

        new Thread(() -> {

            Student student = new Student(
                    studentId,
                    name,
                    email,
                    phone,
                    age,
                    department
            );

            studentDao.insertStudent(student);

            Intent intent = new Intent(MainActivity.this, DetailsActivity.class);

            intent.putExtra("studentId", studentId);
            intent.putExtra("studentName", name);
            intent.putExtra("studentEmail", email);
            intent.putExtra("studentPhone", phone);
            intent.putExtra("studentAge", age);
            intent.putExtra("studentDepartment", department);

            intent.putExtra("studentImage", selectedImage);
            runOnUiThread(() -> startActivity(intent));

        }).start();
    }

    private void displayStudents() {

        new Thread(() -> {

            List<Student> students = studentDao.getAllStudents();

            StringBuilder sb = new StringBuilder();

            for (Student s : students) {

                sb.append("Name: ")
                        .append(s.name)
                        .append("\nID: ")
                        .append(s.studentId)
                        .append("\nDepartment: ")
                        .append(s.department)
                        .append("\n\n");
            }

            runOnUiThread(() ->
                    tvDisplay.setText(sb.toString())
            );

        }).start();
    }

    private void deleteAllStudents() {

        new Thread(() -> {
            studentDao.deleteAll();

            runOnUiThread(() ->
                    tvDisplay.setText("All students deleted")
            );
        }).start();
    }


}
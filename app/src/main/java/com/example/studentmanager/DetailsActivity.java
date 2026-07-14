package com.example.studentmanager;

import android.os.Bundle;
import android.widget.TextView;
import android.content.Intent;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.ImageView;

public class DetailsActivity extends AppCompatActivity {
    ImageView imgDetails;
    TextView tvDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);
        imgDetails = findViewById(R.id.imgDetails);
        tvDetails = findViewById(R.id.tvDetails);

        String studentId = getIntent().getStringExtra("studentId");
        String name = getIntent().getStringExtra("studentName");
        String email = getIntent().getStringExtra("studentEmail");
        String phone = getIntent().getStringExtra("studentPhone");
        int age = getIntent().getIntExtra("studentAge", 0);
        String department = getIntent().getStringExtra("studentDepartment");
        int imageRes = getIntent().getIntExtra(
                "studentImage",
                R.drawable.boy
        );

        imgDetails.setImageResource(imageRes);


        tvDetails.setText(
                "Student ID: " + studentId +
                        "\n\nName: " + name +
                        "\n\nEmail: " + email +
                        "\n\nPhone: " + phone +
                        "\n\nAge: " + age +
                        "\n\nDepartment: " + department
        );

        Button btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(DetailsActivity.this, MainActivity.class);
            startActivity(intent);
        });
    }
}
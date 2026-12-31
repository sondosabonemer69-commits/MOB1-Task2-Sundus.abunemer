package com.example.courseslist;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.courseslist.databinding.ActivityCourseDetailsBinding;

public class CourseDetailsActivity extends AppCompatActivity {

    private ActivityCourseDetailsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityCourseDetailsBinding.inflate(getLayoutInflater());

        setContentView(binding.getRoot());

        String courseName = getIntent().getStringExtra("courseName");

        String lessons = getIntent().getStringExtra("lessons");

        String description = getIntent().getStringExtra("description");

        int imageResource = getIntent().getIntExtra("imageResource", 0);

        binding.tvDetailCourseName.setText(courseName);

        binding.tvDetailLessons.setText(lessons);

        binding.tvDetailDescription.setText(description);

        if (imageResource != 0) {
            binding.imgDetailCourse.setImageResource(imageResource);
        }

        binding.btnBack.setOnClickListener(v -> finish());
    }
}
package com.example.courseslist;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.courseslist.databinding.ItemCourseBinding;

import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    private Context context;
    private List<Course> courseList;

    public CourseAdapter(Context context, List<Course> courseList) {
        this.context = context;
        this.courseList = courseList;
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        ItemCourseBinding binding = ItemCourseBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );

        return new CourseViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(
            @NonNull CourseViewHolder holder, int position) {

        Course course = courseList.get(position);

        holder.binding.tvCourseName.setText(course.getCourseName());
        holder.binding.tvCourseLessons.setText(course.getLessons());
        holder.binding.imgCourse.setImageResource(course.getImageResource());

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(context, CourseDetailsActivity.class);

            intent.putExtra("courseName", course.getCourseName());
            intent.putExtra("lessons", course.getLessons());
            intent.putExtra("description", course.getDescription());
            intent.putExtra("imageResource", course.getImageResource());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return courseList.size();
    }

    public static class CourseViewHolder extends RecyclerView.ViewHolder {

        ItemCourseBinding binding;

        public CourseViewHolder(ItemCourseBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
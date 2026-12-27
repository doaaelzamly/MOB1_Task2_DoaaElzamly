package com.example.courses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.courses.databinding.CourseItemBinding;

import java.util.ArrayList;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {
    private Context context;
    private final ArrayList<Course> CourseList;

    public CourseAdapter(Context context, ArrayList<Course> list) {
        this.context = context;
        CourseList = list;
    }

    public static class CourseViewHolder extends RecyclerView.ViewHolder {

        public CourseItemBinding courseItemBinding;

        public CourseViewHolder(CourseItemBinding courseItemBinding) {super(courseItemBinding.getRoot());
            this.courseItemBinding = courseItemBinding;
        }
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        CourseItemBinding binding = CourseItemBinding.inflate(LayoutInflater.from(context), parent, false);
        return new CourseViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course current = CourseList.get(position);
        holder.courseItemBinding.imageCourse.setImageResource(current.getImageId());
        holder.courseItemBinding.textName.setText(current.getNameId());
        holder.courseItemBinding.textCount.setText(String.valueOf(current.getCount()));
    }

    @Override
    public int getItemCount() {
        return CourseList.size();
    }
}

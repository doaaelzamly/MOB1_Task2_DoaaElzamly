package com.example.courses;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.courses.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;
    private final ArrayList<Course> CourseList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        loadData();

        mainBinding.recyclerview.setAdapter(new CourseAdapter(this, CourseList));
        mainBinding.recyclerview.setLayoutManager(new GridLayoutManager(this, 2));
    }

    private void loadData() {
        CourseList.add(new Course(R.string.architecture, 58, R.drawable.architecture));
        CourseList.add(new Course(R.string.automotive, 30, R.drawable.automotive));
        CourseList.add(new Course(R.string.biology, 90, R.drawable.biology));
        CourseList.add(new Course(R.string.crafts, 121, R.drawable.crafts));
        CourseList.add(new Course(R.string.business, 78, R.drawable.business));
        CourseList.add(new Course(R.string.culinary, 118, R.drawable.culinary));
        CourseList.add(new Course(R.string.design, 423, R.drawable.design));
        CourseList.add(new Course(R.string.ecology, 28, R.drawable.ecology));
        CourseList.add(new Course(R.string.engineering, 67, R.drawable.engineering));
        CourseList.add(new Course(R.string.fashion, 92, R.drawable.fashion));
        CourseList.add(new Course(R.string.finance, 100, R.drawable.finance));
        CourseList.add(new Course(R.string.film, 165, R.drawable.film));
        CourseList.add(new Course(R.string.gaming, 37, R.drawable.gaming));
        CourseList.add(new Course(R.string.geology, 290, R.drawable.geology));
        CourseList.add(new Course(R.string.drawing, 326, R.drawable.drawing));
        CourseList.add(new Course(R.string.history, 189, R.drawable.history));
        CourseList.add(new Course(R.string.journalism, 96, R.drawable.journalism));
        CourseList.add(new Course(R.string.law, 58, R.drawable.law));
        CourseList.add(new Course(R.string.lifestyle, 305, R.drawable.lifestyle));
        CourseList.add(new Course(R.string.music, 212, R.drawable.music));
        CourseList.add(new Course(R.string.painting, 172, R.drawable.painting));
        CourseList.add(new Course(R.string.photography, 321, R.drawable.photography));
        CourseList.add(new Course(R.string.physics, 41, R.drawable.physics));
        CourseList.add(new Course(R.string.tech, 118, R.drawable.tech));
    }
}

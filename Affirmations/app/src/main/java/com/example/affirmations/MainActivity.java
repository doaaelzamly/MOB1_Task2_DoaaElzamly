package com.example.affirmations;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.affirmations.databinding.ActivityMainBinding;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;
    private final ArrayList<Affirmation> AffirmationList = new ArrayList<>();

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

        mainBinding.recyclerview.setAdapter(new AffirmationAdapter(this, AffirmationList));
        mainBinding.recyclerview.setLayoutManager(new LinearLayoutManager(this));
    }

    private void loadData() {
        AffirmationList.add(new Affirmation(R.string.affirmation1, R.drawable.image1));
        AffirmationList.add(new Affirmation(R.string.affirmation2, R.drawable.image2));
        AffirmationList.add(new Affirmation(R.string.affirmation3, R.drawable.image7));
        AffirmationList.add(new Affirmation(R.string.affirmation4, R.drawable.image4));
        AffirmationList.add(new Affirmation(R.string.affirmation5, R.drawable.image5));
        AffirmationList.add(new Affirmation(R.string.affirmation6, R.drawable.image2));
        AffirmationList.add(new Affirmation(R.string.affirmation7, R.drawable.image3));
        AffirmationList.add(new Affirmation(R.string.affirmation8, R.drawable.image8));
        AffirmationList.add(new Affirmation(R.string.affirmation9, R.drawable.image9));
        AffirmationList.add(new Affirmation(R.string.affirmation10, R.drawable.image10));
    }
}

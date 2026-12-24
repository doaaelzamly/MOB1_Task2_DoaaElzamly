package com.example.affirmations;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.affirmations.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private final ArrayList<Affirmation> AffirmationList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        loadData();

        binding.recyclerview.setAdapter(new AffirmationAdapter(this, AffirmationList));
        binding.recyclerview.setLayoutManager(new LinearLayoutManager(this));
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

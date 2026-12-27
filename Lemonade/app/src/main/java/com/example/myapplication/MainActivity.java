package com.example.myapplication;


import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static final String STATE_STEP = "step";
    private static final String STATE_SQUEEZES = "squeezes";

    public static ActivityMainBinding mainBinding;

    private final Random random = new Random();

    private int userStep = 1;
    private int numSqueezes = 0;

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

        if (savedInstanceState != null) {
            userStep = savedInstanceState.getInt(STATE_STEP);
            numSqueezes = savedInstanceState.getInt(STATE_SQUEEZES);
        }
        updateScreen();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_STEP, userStep);
        outState.putInt(STATE_SQUEEZES, numSqueezes);
    }

    public void clickImage(View view) {
        switch (userStep) {
            case 1:
                numSqueezes = random.nextInt(3) + 2; // 2..4 taps
                userStep = 2;
                break;
            case 2:
                numSqueezes--;
                if (numSqueezes == 0) {
                    userStep = 3;
                }
                break;
            case 3:
                userStep = 4;
                break;
            default:
                userStep = 1;
                break;
        }
        updateScreen();
    }

    private void updateScreen() {
        int imageId;
        int textId;
        int descriptionId;
        switch (userStep) {
            case 1:
                imageId = R.drawable.lemon_tree;
                textId = R.string.lemon_select;
                descriptionId = R.string.lemon_tree_description;
                break;
            case 2:
                imageId = R.drawable.lemon_squeeze;
                textId = R.string.lemon_squeeze;
                descriptionId = R.string.lemon_description;
                break;
            case 3:
                imageId = R.drawable.lemon_drink;
                textId = R.string.lemon_drink;
                descriptionId = R.string.lemonade_description;
                break;
            default:
                imageId = R.drawable.lemon_restart;
                textId = R.string.lemon_empty_glass;
                descriptionId = R.string.empty_glass_description;
                break;
        }
        mainBinding.imageLemon.setImageResource(imageId);
        mainBinding.imageLemon.setContentDescription(getString(descriptionId));
        mainBinding.textInstruction.setText(textId);
    }
}

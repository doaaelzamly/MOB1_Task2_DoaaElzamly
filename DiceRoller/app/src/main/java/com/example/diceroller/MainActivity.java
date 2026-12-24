package com.example.diceroller;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.diceroller.databinding.ActivityMainBinding;

import java.util.Random;


public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;
    private static final String STATE_DICE = "dice_value";
    private int DiceValue = 1;
    private final Random random = new Random();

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
            DiceValue = savedInstanceState.getInt(STATE_DICE);
        }
        showDice();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_DICE, DiceValue);
    }

    public void rollDice(View view) {
        DiceValue = random.nextInt(6) + 1; // 1..6
        showDice();
    }

    private void showDice() {
        int imageId;
        switch (DiceValue) {
            case 1:
                imageId = R.drawable.dice_1;
                break;
            case 2:
                imageId = R.drawable.dice_2;
                break;
            case 3:
                imageId = R.drawable.dice_3;
                break;
            case 4:
                imageId = R.drawable.dice_4;
                break;
            case 5:
                imageId = R.drawable.dice_5;
                break;
            default:
                imageId = R.drawable.dice_6;
                break;
        }
        mainBinding.imageDice.setImageResource(imageId);
        mainBinding.imageDice.setContentDescription(String.valueOf(DiceValue));
    }

}
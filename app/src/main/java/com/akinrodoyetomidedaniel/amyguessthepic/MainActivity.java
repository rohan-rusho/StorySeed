package com.akinrodoyetomidedaniel.amyguessthepic;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private AppCompatEditText inputGenre;
    private TextView textResult;
    private AppCompatButton btnSurpriseMe, btnShare, btnCopy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputGenre = findViewById(R.id.inputGenre);
        textResult = findViewById(R.id.textResult);
        btnSurpriseMe = findViewById(R.id.btnSurpriseMe);
        btnShare = findViewById(R.id.btnShare);
        btnCopy = findViewById(R.id.btnCopy);

        btnSurpriseMe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String genre = inputGenre.getText().toString().trim();
                String prompt = getRandomPrompt(genre);
                textResult.setText(prompt);
                btnShare.setVisibility(View.VISIBLE);
                btnCopy.setVisibility(View.VISIBLE);
            }
        });

        // Optional: Add share/copy logic here as needed
    }

    // Returns a random prompt based on genre, or generic if empty
    private String getRandomPrompt(String genre) {
        String[] fantasyPrompts = {
                "A young squire discovers a hidden power in the kingdom's forbidden forest.",
                "A dragon offers to make a deal with a desperate villager.",
                "A magical map leads a group of friends to an ancient artifact."
        };
        String[] scifiPrompts = {
                "A malfunctioning AI gains a sense of humor, causing chaos on a space station.",
                "A time traveler gets stranded in a parallel universe.",
                "Aliens send a mysterious message to Earth, but only a child can decode it."
        };
        String[] romancePrompts = {
                "Two rivals are forced to work together and discover unexpected feelings.",
                "A love letter is delivered to the wrong address, changing two lives forever.",
                "A baker and a musician meet at midnight every week in a small café."
        };
        String[] genericPrompts = {
                "A stranger arrives in town with a secret mission.",
                "A character wakes up with no memory and a strange object in their pocket.",
                "A stormy night brings together unlikely companions.",
                "Someone receives a message that changes the course of their day.",
                "An old photograph sparks a new adventure."
        };

        Random random = new Random();
        if (!TextUtils.isEmpty(genre)) {
            String lc = genre.toLowerCase();
            if (lc.contains("fantasy")) {
                return fantasyPrompts[random.nextInt(fantasyPrompts.length)];
            } else if (lc.contains("sci-fi") || lc.contains("science")) {
                return scifiPrompts[random.nextInt(scifiPrompts.length)];
            } else if (lc.contains("romance") || lc.contains("love")) {
                return romancePrompts[random.nextInt(romancePrompts.length)];
            }
        }
        // Default: pick from all prompts
        String[] allPrompts = new String[fantasyPrompts.length + scifiPrompts.length + romancePrompts.length + genericPrompts.length];
        System.arraycopy(fantasyPrompts, 0, allPrompts, 0, fantasyPrompts.length);
        System.arraycopy(scifiPrompts, 0, allPrompts, fantasyPrompts.length, scifiPrompts.length);
        System.arraycopy(romancePrompts, 0, allPrompts, fantasyPrompts.length + scifiPrompts.length, romancePrompts.length);
        System.arraycopy(genericPrompts, 0, allPrompts, fantasyPrompts.length + scifiPrompts.length + romancePrompts.length, genericPrompts.length);

        return allPrompts[random.nextInt(allPrompts.length)];
    }
}
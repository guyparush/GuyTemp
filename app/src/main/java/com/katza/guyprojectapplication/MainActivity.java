package com.katza.guyprojectapplication;

import android.os.Bundle;
import android.content.Intent;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.View;
import android.widget.Button;
import android.widget.Toast;
public class MainActivity extends AppCompatActivity {
    private Button btnPoeltl, btnTrivia, btnTeams, btnLeaderboard;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btnPoeltl = findViewById(R.id.btnPoeltl);
        btnTrivia = findViewById(R.id.btnTrivia);
        btnTeams = findViewById(R.id.btnTeams);
        btnLeaderboard = findViewById(R.id.btnLeaderboard);
        btnPoeltl.setOnClickListener((View v) -> {

        });
        btnPoeltl.setOnClickListener(v -> {
            Toast.makeText(this, "Poeltl", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, PoeltlActivity.class);
            startActivity(intent);
        });

        btnTrivia.setOnClickListener(v -> {
            Toast.makeText(this, "Football Trivia", Toast.LENGTH_SHORT).show();
        });

        btnTeams.setOnClickListener(v -> {
            Toast.makeText(this, "Guess the Player", Toast.LENGTH_SHORT).show();
        });

        btnLeaderboard.setOnClickListener(v -> {
            Toast.makeText(this, "Leaderboard", Toast.LENGTH_SHORT).show();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {

            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
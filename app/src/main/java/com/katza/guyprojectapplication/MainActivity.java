
package com.katza.guyprojectapplication;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class MainActivity extends AppCompatActivity {

    private Button btnPoeltl, btnTrivia, btnTeams, btnLeaderboard;
    private Button btnLogin, btnRegister, btnLogout;
    private TextView tvUsername;

    private FirebaseAuth auth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        FootballApi api = new FootballApi(this);
        api.getPlayers();
        // Game buttons
        btnPoeltl = findViewById(R.id.btnPoeltl);
        btnTrivia = findViewById(R.id.btnTrivia);
        btnTeams = findViewById(R.id.btnTeams);
        btnLeaderboard = findViewById(R.id.btnLeaderboard);

        // Account buttons
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
        btnLogout = findViewById(R.id.btnLogout);
        tvUsername = findViewById(R.id.tvUsername);

        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Login
        btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    LoginActivity.class);
            startActivity(intent);
        });

        // Register
        btnRegister.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    RegisterActivity.class);
            startActivity(intent);
        });

        // Logout
        btnLogout.setOnClickListener(v -> {
            auth.signOut();
            updateAccountUI();

            Toast.makeText(this, "Logged out",
                    Toast.LENGTH_SHORT).show();
        });

        // Poeltl
        btnPoeltl.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    PoeltlActivity.class);
            startActivity(intent);
        });

        // Trivia
        btnTrivia.setOnClickListener(v -> {
            Toast.makeText(this, "Football Trivia",
                    Toast.LENGTH_SHORT).show();
        });

        // Teams
        btnTeams.setOnClickListener(v -> {
            Toast.makeText(this, "Guess the Player",
                    Toast.LENGTH_SHORT).show();
        });

        // Leaderboard
        btnLeaderboard.setOnClickListener(v -> {
            Toast.makeText(this, "Leaderboard",
                    Toast.LENGTH_SHORT).show();
        });

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);

                    return insets;
                });
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateAccountUI();
    }

    private void updateAccountUI() {

        if (auth.getCurrentUser() == null) {

            tvUsername.setText("Guest");

            btnLogin.setVisibility(View.VISIBLE);
            btnRegister.setVisibility(View.VISIBLE);
            btnLogout.setVisibility(View.GONE);

        } else {

            btnLogin.setVisibility(View.GONE);
            btnRegister.setVisibility(View.GONE);
            btnLogout.setVisibility(View.VISIBLE);

            String uid = auth.getCurrentUser().getUid();

            tvUsername.setText("Loading...");

            db.collection("users")
                    .document(uid)
                    .get()
                    .addOnSuccessListener(document -> {

                        if (auth.getCurrentUser() == null) {
                            return;
                        }

                        if (document.exists()) {

                            String username =
                                    document.getString("username");

                            if (username != null) {
                                tvUsername.setText("Hello, " + username);
                            }

                        } else {
                            tvUsername.setText("Logged in");
                        }
                    })
                    .addOnFailureListener(e ->
                            tvUsername.setText("Logged in"));
        }
    }
}

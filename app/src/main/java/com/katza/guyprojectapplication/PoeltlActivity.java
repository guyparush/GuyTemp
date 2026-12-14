
package com.katza.guyprojectapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import androidx.appcompat.app.AppCompatActivity;

public class PoeltlActivity extends AppCompatActivity {

    private PoeltlGame game;

    private EditText etPlayerGuess;
    private Button btnGuess;
    private TextView tvFeedback;
    private TextView tvAttempts;

    private final int MAX_ATTEMPTS = 8;
    private FirebaseFirestore db;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_poeltl);

        etPlayerGuess = findViewById(R.id.etPlayerGuess);
        btnGuess = findViewById(R.id.btnGuess);
        tvFeedback = findViewById(R.id.tvFeedback);
        tvAttempts = findViewById(R.id.tvAttempts);

        db = FirebaseFirestore.getInstance();

        btnGuess.setEnabled(false);

        loadPlayersFromFirebase();

        tvAttempts.setText("Attempts: 0/" + MAX_ATTEMPTS);

        btnGuess.setOnClickListener(v -> checkPlayerGuess());
    }

    private void loadPlayersFromFirebase() {
    }

    private void checkPlayerGuess() {

            String guess = etPlayerGuess.getText().toString().trim();

            if (guess.isEmpty()) {
                tvFeedback.setText("Please enter a player's name");
                return;
            }

            Players guessedPlayer = game.findPlayer(guess);

            if (guessedPlayer == null) {
                tvFeedback.setText("Player not found. Try another player.");
                return;
            }

            boolean correct = game.checkGuess(guess);

            tvAttempts.setText("Attempts: " +
                    game.getAttempts() + "/" + MAX_ATTEMPTS);

            if (correct) {
                tvFeedback.setText("Correct! The player is " +
                        game.getSecretPlayer().getName());

                btnGuess.setEnabled(false);
            }
            else if (game.getAttempts() >= MAX_ATTEMPTS) {
                tvFeedback.setText("Game over! The player was " +
                        game.getSecretPlayer().getName());

                btnGuess.setEnabled(false);
            }
            else {
                tvFeedback.setText(game.getHint(guessedPlayer));
            }

            etPlayerGuess.setText("");
        }

    }


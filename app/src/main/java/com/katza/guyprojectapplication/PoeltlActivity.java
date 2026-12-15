
package com.katza.guyprojectapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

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

        db.collection("players")
                .get()
                .addOnSuccessListener(querySnapshot -> {

                    ArrayList<Players> playersList = new ArrayList<>();

                    for (QueryDocumentSnapshot document : querySnapshot) {

                        String name = document.getString("name");
                        Long age = document.getLong("age");
                        String nationality = document.getString("nationality");
                        String position = document.getString("position");
                        String team = document.getString("team");

                        if (name != null && age != null &&
                                nationality != null && position != null &&
                                team != null) {

                            Players player = new Players(
                                    name,
                                    age.intValue(),
                                    nationality,
                                    position,
                                    team
                            );

                            playersList.add(player);
                        }
                    }

                    if (playersList.isEmpty()) {
                        tvFeedback.setText("No players found in Firebase");
                        return;
                    }

                    Players[] players = playersList.toArray(new Players[0]);

                    game = new PoeltlGame(players);

                    btnGuess.setEnabled(true);

                    tvFeedback.setText("Game is ready! Guess the player.");

                })
                .addOnFailureListener(e -> {
                    tvFeedback.setText("Failed to load players: " + e.getMessage());
                });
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


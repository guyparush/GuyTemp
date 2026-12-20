
package com.katza.guyprojectapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;

public class PoeltlActivity extends AppCompatActivity {

    private PoeltlGame game;

    private EditText etPlayerGuess;
    private Button btnGuess;
    private TextView tvFeedback;
    private TextView tvAttempts;
    private TableLayout tableGuesses;

    private final int MAX_ATTEMPTS = 8;
    private FirebaseFirestore db;

    private final int GREEN = Color.rgb(22, 131, 74);
    private final int YELLOW = Color.rgb(214, 163, 41);
    private final int GRAY = Color.rgb(38, 59, 50);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_poeltl);

        etPlayerGuess = findViewById(R.id.etPlayerGuess);
        btnGuess = findViewById(R.id.btnGuess);
        tvFeedback = findViewById(R.id.tvFeedback);
        tvAttempts = findViewById(R.id.tvAttempts);
        tableGuesses = findViewById(R.id.tableGuesses);

        db = FirebaseFirestore.getInstance();

        btnGuess.setEnabled(false);

        loadPlayersFromFirebase();

        tvAttempts.setText("ניסיונות: 0/" + MAX_ATTEMPTS);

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
                        tvFeedback.setText("לא נמצאו שחקנים ב-Firebase");
                        return;
                    }

                    Players[] players = playersList.toArray(new Players[0]);

                    game = new PoeltlGame(players);
                    for (int i = 0; i < players.length; i++) {
                        android.util.Log.d("PLAYER_CHECK", "Player: [" + players[i].getName() + "]");
                    }
                    btnGuess.setEnabled(true);

                    tvFeedback.setText("המשחק מוכן! בהצלחה");
                })
                .addOnFailureListener(e -> {
                    tvFeedback.setText("טעינת השחקנים נכשלה: " + e.getMessage());
                });
    }

    private void checkPlayerGuess() {

        String guess = etPlayerGuess.getText().toString().trim();

        if (guess.isEmpty()) {
            tvFeedback.setText("נא להכניס שם של שחקן");
            return;
        }

        Players guessedPlayer = game.findPlayer(guess);

        if (guessedPlayer == null) {
            tvFeedback.setText("השחקן לא נמצא. נסה שוב.");
            return;
        }

        boolean correct = game.checkGuess(guess);

        addGuessToTable(guessedPlayer);

        tvAttempts.setText("ניסיונות: " +
                game.getAttempts() + "/" + MAX_ATTEMPTS);

        if (correct) {

            tvFeedback.setText("כל הכבוד! ניחשת נכון: " +
                    game.getSecretPlayer().getName());

            btnGuess.setEnabled(false);

        } else if (game.getAttempts() >= MAX_ATTEMPTS) {

            tvFeedback.setText("המשחק הסתיים! השחקן היה: " +
                    game.getSecretPlayer().getName());

            btnGuess.setEnabled(false);

        } else {

            tvFeedback.setText("נסה שוב!");
        }

        etPlayerGuess.setText("");
    }

    private void addGuessToTable(Players guessedPlayer) {

        Players secret = game.getSecretPlayer();

        TableRow row = new TableRow(this);
        row.setLayoutDirection(android.view.View.LAYOUT_DIRECTION_RTL);

        TextView nameCell = createCell(guessedPlayer.getName(), GRAY);

        TextView ageCell = createCell(
                String.valueOf(guessedPlayer.getAge()),
                getAgeColor(guessedPlayer.getAge(), secret.getAge())
        );

        TextView nationalityCell = createCell(
                guessedPlayer.getNationality(),
                guessedPlayer.getNationality().equals(secret.getNationality())
                        ? GREEN : GRAY
        );

        TextView positionCell = createCell(
                guessedPlayer.getPosition(),
                getPositionColor(
                        guessedPlayer.getPosition(),
                        secret.getPosition()
                )
        );

        TextView teamCell = createCell(
                guessedPlayer.getTeam(),
                guessedPlayer.getTeam().equals(secret.getTeam())
                        ? GREEN : GRAY
        );

        row.addView(nameCell);
        row.addView(ageCell);
        row.addView(nationalityCell);
        row.addView(positionCell);
        row.addView(teamCell);

        tableGuesses.addView(row);
    }

    private TextView createCell(String text, int color) {

        TextView cell = new TextView(this);

        cell.setText(text);
        cell.setTextColor(Color.WHITE);
        cell.setBackgroundColor(color);
        cell.setGravity(Gravity.CENTER);
        cell.setPadding(12, 16, 12, 16);
        cell.setTextSize(14);

        TableRow.LayoutParams params = new TableRow.LayoutParams(
                TableRow.LayoutParams.WRAP_CONTENT,
                TableRow.LayoutParams.WRAP_CONTENT
        );

        params.setMargins(3, 3, 3, 3);

        cell.setLayoutParams(params);

        return cell;
    }

    private int getAgeColor(int guessedAge, int secretAge) {

        int difference = Math.abs(guessedAge - secretAge);

        if (difference == 0) {
            return GREEN;
        }

        if (difference == 1) {
            return YELLOW;
        }

        return GRAY;
    }

    private int getPositionColor(String guessedPosition,
                                 String secretPosition) {

        if (guessedPosition.equals(secretPosition)) {
            return GREEN;
        }

        int guessedGroup = getPositionGroup(guessedPosition);
        int secretGroup = getPositionGroup(secretPosition);

        if (guessedGroup != -1 && secretGroup != -1 &&
                Math.abs(guessedGroup - secretGroup) == 1) {
            return YELLOW;
        }

        return GRAY;
    }

    private int getPositionGroup(String position) {

        switch (position) {

            case "בלם":
            case "מגן ימני":
            case "מגן שמאלי":
                return 0;

            case "קשר אחורי":
            case "קשר מרכזי":
            case "קשר התקפי":
                return 1;

            case "חלוץ":
            case "כנף ימין":
            case "כנף שמאל":
                return 2;

            default:
                return -1;
        }
    }
}


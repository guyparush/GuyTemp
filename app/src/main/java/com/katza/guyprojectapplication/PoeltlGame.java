
package com.katza.guyprojectapplication;

import java.util.Random;

public class PoeltlGame {

    private Players secretPlayer;
    private Players[] players;
    private int attempts;

    public PoeltlGame(Players[] players) {
        if (players == null || players.length == 0) {
            throw new IllegalArgumentException("אין שחקנים במשחק");
        }

        this.players = players;

        Random random = new Random();
        int randomIndex = random.nextInt(players.length);

        secretPlayer = players[randomIndex];
        attempts = 0;
    }

    public Players findPlayer(String name) {

        if (name == null) {
            return null;
        }

        for (int i = 0; i < players.length; i++) {

            if (players[i] != null &&
                    players[i].getName() != null &&
                    players[i].getName().trim().equalsIgnoreCase(name.trim())) {

                return players[i];
            }
        }

        return null;
    }

    public boolean checkGuess(String guess) {
        attempts++;

        return secretPlayer.getName().trim().equalsIgnoreCase(guess.trim());
    }

    public String getHint(Players guessPlayer) {

        String hint = "";

        if (guessPlayer.getAge() == secretPlayer.getAge()) {
            hint += "גיל: נכון!\n";
        } else if (guessPlayer.getAge() > secretPlayer.getAge()) {
            hint += "גיל: השחקן הסודי צעיר יותר.\n";
        } else {
            hint += "גיל: השחקן הסודי מבוגר יותר.\n";
        }

        if (guessPlayer.getPosition().equals(secretPlayer.getPosition())) {
            hint += "עמדה: נכון!\n";
        } else {
            hint += "עמדה: לא נכון.\n";
        }

        if (guessPlayer.getTeam().equals(secretPlayer.getTeam())) {
            hint += "קבוצה: נכון!\n";
        } else {
            hint += "קבוצה: לא נכון.\n";
        }

        return hint;
    }

    public int getAttempts() {
        return attempts;
    }

    public Players getSecretPlayer() {
        return secretPlayer;
    }
}

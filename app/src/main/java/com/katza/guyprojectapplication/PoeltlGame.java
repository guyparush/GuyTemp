
package com.katza.guyprojectapplication;

import java.util.Random;

public class PoeltlGame {

    private Players secretPlayer;
    private Players[] players;
    private int attempts;

    public PoeltlGame(Players[] players) {
        this.players = players;

        Random random = new Random();
        int randomIndex = random.nextInt(players.length);

        secretPlayer = players[randomIndex];
        attempts = 0;
    }

    public Players findPlayer(String name) {

        for (int i = 0; i < players.length; i++) {
            if (players[i].getName().equalsIgnoreCase(name.trim())) {
                return players[i];
            }
        }

        return null;
    }

    public boolean checkGuess(String guess) {
        attempts++;

        return secretPlayer.getName().equalsIgnoreCase(guess.trim());
    }

    public String getHint(Players guessPlayer) {

        String hint = "";

        if (guessPlayer.getAge() == secretPlayer.getAge()) {
            hint += "Age: Correct!\n";
        } else if (guessPlayer.getAge() > secretPlayer.getAge()) {
            hint += "Age: The secret player is younger.\n";
        } else {
            hint += "Age: The secret player is older.\n";
        }

        if (guessPlayer.getPosition().equalsIgnoreCase(secretPlayer.getPosition())) {
            hint += "Position: Correct!\n";
        } else {
            hint += "Position: Incorrect.\n";
        }

        if (guessPlayer.getTeam().equalsIgnoreCase(secretPlayer.getTeam())) {
            hint += "Team: Correct!\n";
        } else {
            hint += "Team: Incorrect.\n";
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

package com.anushka.snakegame.util;

import java.io.*;

public class HighScoreManager {

    private static final String FILE_NAME = "highscore.txt";

    public static int loadHighScore() {

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {

                saveHighScore(0);
                return 0;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));

            int score = Integer.parseInt(reader.readLine());

            reader.close();

            return score;

        } catch (Exception e) {

            return 0;
        }
    }

    public static void saveHighScore(int score) {

        try {

            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));

            writer.write(String.valueOf(score));

            writer.close();

        } catch (Exception ignored) {

        }
    }

    public static boolean isNewHighScore(int score) {

        return score > loadHighScore();
    }

    public static void updateHighScore(int score) {

        if (score > loadHighScore()) {

            saveHighScore(score);
        }
    }

}
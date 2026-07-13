package com.anushka.snakegame.ui;

import com.anushka.snakegame.game.GameMode;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class Display {

    public void draw(GraphicsContext gc,
                     GameMode mode,
                     int score,
                     int level,
                     int applesCollected,
                     int applesNeeded,
                     int highScore) {


        // TOP BAR


        gc.setFill(Color.web("#111111"));
        gc.fillRect(0, 0, 800, 60);

        gc.setStroke(Color.web("#FF073A"));
        gc.strokeLine(0, 60, 800, 60);

        gc.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));


        // ENDLESS MODE


        if (mode == GameMode.ENDLESS) {

            gc.setFill(Color.web("#39FF14"));
            gc.fillText("Mode : ENDLESS", 20, 35);

            gc.setFill(Color.WHITE);
            gc.fillText("Score : " + score, 280, 35);

            gc.setFill(Color.GOLD);
            gc.fillText("High Score : " + highScore, 500, 35);
        }


        // CAMPAIGN MODE


        else {

            gc.setFill(Color.web("#39FF14"));
            gc.fillText("Mode : LEVEL " + level, 20, 35);

            gc.setFill(Color.WHITE);
            gc.fillText("Score : " + score, 280, 35);

            gc.setFill(Color.GOLD);
            gc.fillText(
                    "Apples : "
                            + applesCollected
                            + " / "
                            + applesNeeded,
                    500,
                    35
            );
        }
    }
}
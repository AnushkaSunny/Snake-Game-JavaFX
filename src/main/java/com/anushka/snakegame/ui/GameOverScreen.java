package com.anushka.snakegame.ui;

import com.anushka.snakegame.Main;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class GameOverScreen extends Stage {

    public GameOverScreen(boolean won, int score, int highScore) {

        initModality(Modality.APPLICATION_MODAL);

        setTitle(won ? "You Win!" : "Game Over");
        setResizable(false);

        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color:#111111;");

        Label title = new Label(
                won ? "YOU WIN!" : "GAME OVER"
        );

        title.setFont(Font.font("Bahnschrift", FontWeight.BOLD, 40));

        title.setTextFill(
                won
                        ? Color.LIMEGREEN
                        : Color.web("#FF073A")
        );

        Label scoreLabel =
                new Label("Final Score : " + score);

        scoreLabel.setFont(
                Font.font("Segoe UI", FontWeight.BOLD, 22)
        );

        scoreLabel.setTextFill(Color.WHITE);

        Label highScoreLabel =
                new Label("High Score : " + highScore);

        highScoreLabel.setFont(
                Font.font("Segoe UI", FontWeight.BOLD, 22)
        );

        highScoreLabel.setTextFill(Color.GOLD);

        Button playAgain = new Button("PLAY AGAIN");

        playAgain.setPrefSize(220,45);

        playAgain.setStyle(
                "-fx-background-color:#39FF14;" +
                        "-fx-text-fill:black;" +
                        "-fx-font-size:18;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:10;"
        );

        Button exit = new Button("EXIT");

        exit.setPrefSize(220,45);

        exit.setStyle(
                "-fx-background-color:#FF073A;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:18;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:10;"
        );

        playAgain.setOnAction(e -> {

            close();

            Main.showMainMenu();

        });

        exit.setOnAction(e -> {

            close();

            Main.getPrimaryStage().close();

        });

        root.getChildren().addAll(

                title,

                scoreLabel,

                highScoreLabel,

                playAgain,

                exit

        );

        Scene scene = new Scene(root,420,380);

        setScene(scene);

    }

}
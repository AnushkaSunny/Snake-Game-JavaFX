package com.anushka.snakegame.ui;

import com.anushka.snakegame.util.HighScoreManager;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class MainMenu extends VBox {

    private final Label title;
    private final Label endless;
    private final Label adventure;
    private final Label exit;

    private final Label highScoreTitle;
    private final Label highScoreValue;

    private final Label controls;

    private int selectedIndex = 0;

    private final Label[] options;

    public MainMenu() {

        setAlignment(Pos.CENTER);
        setSpacing(15);
        setStyle("-fx-background-color: #050505;");

        title = new Label("S N A K E   G A M E");
        title.setFont(Font.font("Bahnschrift", FontWeight.BOLD, 58));
        title.setTextFill(Color.web("#FF073A"));

        endless = new Label("Endless Mode");
        adventure = new Label("Adventure Mode");
        exit = new Label("Exit");

        options = new Label[]{
                endless,
                adventure,
                exit
        };

        for (Label option : options) {
            option.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
            option.setTextFill(Color.web("#E5E5E5"));
        }

        highScoreTitle = new Label("Highest Score");
        highScoreTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        highScoreTitle.setTextFill(Color.GOLD);

        highScoreValue = new Label(String.valueOf(HighScoreManager.loadHighScore()));
        highScoreValue.setFont(Font.font("Bahnschrift", FontWeight.BOLD, 34));
        highScoreValue.setTextFill(Color.web("#39FF14"));

        controls = new Label("↑ ↓ / W S   Navigate      ENTER   Select");
        controls.setFont(Font.font("Consolas", 16));
        controls.setTextFill(Color.web("#39FF14"));

        Region topSpace = new Region();
        topSpace.setPrefHeight(40);

        Region titleGap = new Region();
        titleGap.setPrefHeight(30);

        Region bottomGap = new Region();
        bottomGap.setPrefHeight(40);

        updateSelection();

        getChildren().addAll(
                topSpace,
                title,
                titleGap,

                endless,
                adventure,
                exit,

                bottomGap,

                highScoreTitle,
                highScoreValue,

                controls
        );
    }

    public void moveUp() {

        selectedIndex--;

        if (selectedIndex < 0)
            selectedIndex = options.length - 1;

        updateSelection();
    }

    public void moveDown() {

        selectedIndex++;

        if (selectedIndex >= options.length)
            selectedIndex = 0;

        updateSelection();
    }

    public int getSelectedIndex() {
        return selectedIndex;
    }

    private void updateSelection() {

        for (int i = 0; i < options.length; i++) {

            options[i].setText(options[i].getText().replace("▶ ", ""));

            if (i == selectedIndex) {

                options[i].setText("▶ " + options[i].getText());
                options[i].setTextFill(Color.web("#39FF14"));
                options[i].setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 32));

            } else {

                options[i].setTextFill(Color.web("#E5E5E5"));
                options[i].setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
            }
        }

        // Make Exit red when selected
        if (selectedIndex == 2) {
            exit.setTextFill(Color.web("#FF073A"));
        }
    }

    public String getSelectedOption() {
        return options[selectedIndex].getText().replace("▶ ", "");
    }
}
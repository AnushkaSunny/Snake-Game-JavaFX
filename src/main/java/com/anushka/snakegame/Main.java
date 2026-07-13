package com.anushka.snakegame;

import com.anushka.snakegame.game.Game;
import com.anushka.snakegame.game.GameMode;
import com.anushka.snakegame.ui.MainMenu;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) {

        primaryStage = stage;

        stage.setTitle("Snake Game");
        stage.setResizable(false);

        showMainMenu();

        stage.show();
    }

    public static void showMainMenu() {

        MainMenu menu = new MainMenu();

        Scene scene = new Scene(menu, 800, 600);

        scene.setOnKeyPressed(event -> {

            switch (event.getCode()) {

                case UP:
                case W:
                    menu.moveUp();
                    break;

                case DOWN:
                case S:
                    menu.moveDown();
                    break;

                case ENTER:

                    switch (menu.getSelectedIndex()) {

                        case 0:
                            startGame(GameMode.ENDLESS);
                            break;

                        case 1:
                            startGame(GameMode.ADVENTURE);
                            break;

                        case 2:
                            System.out.println("High Scores");
                            break;

                        case 3:
                            primaryStage.close();
                            break;
                    }

                    break;

                default:
                    break;
            }

        });

        primaryStage.setScene(scene);

        menu.requestFocus();
    }

    public static void startGame(GameMode mode) {

        Game game = new Game(mode);

        Scene scene = new Scene(game, 800, 600);

        primaryStage.setScene(scene);

        game.requestFocus();
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
package com.anushka.snakegame.game;

import com.anushka.snakegame.ui.Display;
import com.anushka.snakegame.ui.GameOverScreen;
import com.anushka.snakegame.util.HighScoreManager;
import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class Game extends Pane {

    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;
    public static final int CELL_SIZE = 20;

    private static final int HUD_HEIGHT = 60;

    private static final int ROWS =
            (HEIGHT - HUD_HEIGHT) / CELL_SIZE;

    private static final int COLS =
            WIDTH / CELL_SIZE;

    private final Canvas canvas;
    private final GraphicsContext gc;

    private final Snake snake;
    private final Food food;

    private final Display display;

    private final GameMode gameMode;

    // Adventure Mode

    private final LevelManager levelManager;
    private Level currentLevel;

    private long lastUpdate = 0;

    private long gameSpeed = 150_000_000;

    private int score = 0;

    private int highScore =
            HighScoreManager.loadHighScore();

    private int applesCollected = 0;

    private GameState gameState =
            GameState.RUNNING;

    private AnimationTimer timer;

    public Game(GameMode gameMode) {

        this.gameMode = gameMode;

        setPrefSize(WIDTH, HEIGHT);

        canvas = new Canvas(WIDTH, HEIGHT);

        gc = canvas.getGraphicsContext2D();

        snake = new Snake();

        food = new Food();

        display = new Display();

        levelManager = new LevelManager();

        currentLevel = levelManager.getLevel(1);

        if (gameMode == GameMode.ADVENTURE) {

            gameSpeed = currentLevel.getSpeed();

        }

        food.respawn(snake);

        getChildren().add(canvas);

        setFocusTraversable(true);

        setOnKeyPressed(this::handleKeyPress);

        draw();

        timer = new AnimationTimer() {

            @Override
            public void handle(long now) {

                if (now - lastUpdate < gameSpeed)
                    return;

                update();

                draw();

                lastUpdate = now;
            }
        };

        timer.start();
    }

    private void update() {

        Snake.Segment head = snake.getBody().getFirst();

        int nextX = head.x;
        int nextY = head.y;

        switch (snake.getDirection()) {

            case UP:
                nextY--;
                break;

            case DOWN:
                nextY++;
                break;

            case LEFT:
                nextX--;
                break;

            case RIGHT:
                nextX++;
                break;
        }


        // ENDLESS MODE


        if (gameMode == GameMode.ENDLESS) {

            if (nextX < 0)
                nextX = COLS - 1;
            else if (nextX >= COLS)
                nextX = 0;

            if (nextY < 0)
                nextY = ROWS - 1;
            else if (nextY >= ROWS)
                nextY = 0;
        }


        // ADVENTURE MODE


        else {

            // Border collision

            if (nextX < 0 ||
                    nextX >= COLS ||
                    nextY < 0 ||
                    nextY >= ROWS) {

                gameOver();
                return;
            }

            // Wall collision

            for (Wall wall : currentLevel.getWalls()) {

                if (wall.getX() == nextX &&
                        wall.getY() == nextY) {

                    gameOver();
                    return;
                }
            }
        }

        boolean grow =
                nextX == food.getX()
                        && nextY == food.getY();

        snake.moveTo(nextX, nextY, grow);


        // SELF COLLISION


        if (snake.hitItself()) {

            gameOver();
            return;
        }

        // FOOD EATEN

        if (grow) {

            score++;

            applesCollected++;

            if (score > highScore) {

                highScore = score;

                HighScoreManager.updateHighScore(highScore);

            }

            // Endless speed increase

            if (gameMode == GameMode.ENDLESS &&
                    score % 10 == 0 &&
                    gameSpeed > 60_000_000) {

                gameSpeed -= 8_000_000;

            }

            // Adventure complete level

            if (gameMode == GameMode.ADVENTURE &&
                    applesCollected >= currentLevel.getApplesRequired()) {

                applesCollected = 0;

                if (currentLevel.getLevelNumber()
                        < levelManager.getLevelCount()) {

                    currentLevel = levelManager.getLevel(
                            currentLevel.getLevelNumber() + 1
                    );

                    gameSpeed = currentLevel.getSpeed();

                } else {

                    timer.stop();

                    new GameOverScreen(
                            true,
                            score,
                            highScore
                    ).show();

                    return;
                }

            }

            // Spawn food

            do {

                food.respawn(snake);

            } while (foodInsideWall());

        }

    }

    private boolean foodInsideWall() {

        if (gameMode == GameMode.ENDLESS)
            return false;

        for (Wall wall : currentLevel.getWalls()) {

            if (wall.getX() == food.getX() &&
                    wall.getY() == food.getY()) {

                return true;

            }

        }

        return false;

    }

    private void draw() {

        // Background
        gc.setFill(Color.web("#1E1E1E"));
        gc.fillRect(0, 0, WIDTH, HEIGHT);

        // Grid
        gc.setStroke(Color.web("#2F2F2F"));

        for (int x = 0; x <= WIDTH; x += CELL_SIZE) {
            gc.strokeLine(x, HUD_HEIGHT, x, HEIGHT);
        }

        for (int y = HUD_HEIGHT; y <= HEIGHT; y += CELL_SIZE) {
            gc.strokeLine(0, y, WIDTH, y);
        }

        // Adventure Mode Border
        if (gameMode == GameMode.ADVENTURE) {

            gc.setFill(Color.BLACK);

            int border = 8;

            // Top
            gc.fillRect(
                    0,
                    HUD_HEIGHT,
                    WIDTH,
                    border
            );

            // Bottom
            gc.fillRect(
                    0,
                    HEIGHT - border,
                    WIDTH,
                    border
            );

            // Left
            gc.fillRect(
                    0,
                    HUD_HEIGHT,
                    border,
                    HEIGHT - HUD_HEIGHT
            );

            // Right
            gc.fillRect(
                    WIDTH - border,
                    HUD_HEIGHT,
                    border,
                    HEIGHT - HUD_HEIGHT
            );
        }
        // Adventure Walls
        if (gameMode == GameMode.ADVENTURE) {

            gc.setFill(Color.BLACK);

            for (Wall wall : currentLevel.getWalls()) {

                gc.fillRoundRect(
                        wall.getX() * CELL_SIZE,
                        HUD_HEIGHT + wall.getY() * CELL_SIZE,
                        CELL_SIZE,
                        CELL_SIZE,
                        6,
                        6
                );
            }
        }

        // Snake
        gc.setFill(Color.LIMEGREEN);

        for (Snake.Segment segment : snake.getBody()) {

            gc.fillRoundRect(
                    segment.x * CELL_SIZE,
                    HUD_HEIGHT + segment.y * CELL_SIZE,
                    CELL_SIZE,
                    CELL_SIZE,
                    8,
                    8
            );
        }

        // Food
        gc.setFill(Color.RED);

        gc.fillOval(
                food.getX() * CELL_SIZE,
                HUD_HEIGHT + food.getY() * CELL_SIZE,
                CELL_SIZE,
                CELL_SIZE
        );

        // HUD
        display.draw(
                gc,
                gameMode,
                score,
                currentLevel.getLevelNumber(),
                applesCollected,
                currentLevel.getApplesRequired(),
                highScore
        );

    }

    private void gameOver() {

        if (gameState == GameState.GAME_OVER)
            return;

        gameState = GameState.GAME_OVER;

        timer.stop();

        if (score > highScore) {

            highScore = score;

            HighScoreManager.updateHighScore(highScore);

        }

        GameOverScreen screen =
                new GameOverScreen(false,score, highScore);

        screen.show();

    }

    private void handleKeyPress(KeyEvent event) {

        switch (event.getCode()) {

            case UP:
            case W:

                if (snake.getDirection() != Direction.DOWN)
                    snake.setDirection(Direction.UP);

                break;

            case DOWN:
            case S:

                if (snake.getDirection() != Direction.UP)
                    snake.setDirection(Direction.DOWN);

                break;

            case LEFT:
            case A:

                if (snake.getDirection() != Direction.RIGHT)
                    snake.setDirection(Direction.LEFT);

                break;

            case RIGHT:
            case D:

                if (snake.getDirection() != Direction.LEFT)
                    snake.setDirection(Direction.RIGHT);

                break;

            default:
                break;

        }

    }
}
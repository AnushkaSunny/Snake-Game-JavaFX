package com.anushka.snakegame.game;

import java.util.Random;

public class Food {

    private static final int HUD_HEIGHT = 60;

    private static final int COLS =
            Game.WIDTH / Game.CELL_SIZE;

    private static final int ROWS =
            (Game.HEIGHT - HUD_HEIGHT) / Game.CELL_SIZE;

    private int x;
    private int y;

    private final Random random = new Random();

    public Food() {

        x = 0;
        y = 0;
    }


     // Spawns food in a random free cell

    public void respawn(Snake snake) {

        do {

            x = random.nextInt(COLS);
            y = random.nextInt(ROWS);

        } while (snake.occupies(x, y));
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
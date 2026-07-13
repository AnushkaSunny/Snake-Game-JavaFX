package com.anushka.snakegame.game;

import java.util.ArrayList;
import java.util.List;

public class Level {

    private final int levelNumber;
    private final int applesRequired;
    private final long speed;

    private final List<Wall> walls;

    public Level(int levelNumber, int applesRequired, long speed) {

        this.levelNumber = levelNumber;
        this.applesRequired = applesRequired;
        this.speed = speed;

        this.walls = new ArrayList<>();
    }

    public int getLevelNumber() {
        return levelNumber;
    }

    public int getApplesRequired() {
        return applesRequired;
    }

    public long getSpeed() {
        return speed;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    public void addWall(int x, int y) {
        walls.add(new Wall(x, y));
    }

}
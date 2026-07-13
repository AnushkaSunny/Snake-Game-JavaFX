package com.anushka.snakegame.game;

import java.util.ArrayList;
import java.util.List;

public class LevelManager {

    private final List<Level> levels = new ArrayList<>();

    public LevelManager() {

        createLevels();

    }

    private void createLevels() {


        // LEVEL 1


        Level level1 = new Level(
                1,
                10,
                160_000_000
        );

        levels.add(level1);


        // LEVEL 2


        Level level2 = new Level(
                2,
                10,
                145_000_000
        );

        for (int x = 12; x <= 27; x++) {

            level2.addWall(x,12);

        }

        levels.add(level2);


        // LEVEL 3


        Level level3 = new Level(
                3,
                10,
                130_000_000
        );

        for (int y = 6; y <= 20; y++) {

            level3.addWall(20,y);

        }

        levels.add(level3);


        // LEVEL 4


        Level level4 = new Level(
                4,
                10,
                115_000_000
        );

        for(int x=14;x<=26;x++)
            level4.addWall(x,13);

        for(int y=8;y<=18;y++)
            level4.addWall(20,y);

        levels.add(level4);


        // LEVEL 5


        Level level5 = new Level(
                5,
                10,
                100_000_000
        );

        for(int x=8;x<=32;x++){

            level5.addWall(x,8);
            level5.addWall(x,18);

        }

        levels.add(level5);


        // LEVEL 6


        Level level6 = new Level(
                6,
                10,
                85_000_000
        );

        for(int y=5;y<=21;y++){

            level6.addWall(12,y);
            level6.addWall(28,y);

        }

        levels.add(level6);


        // LEVEL 7


        Level level7 = new Level(
                7,
                10,
                72_000_000
        );

        for(int x=12;x<=28;x++){

            level7.addWall(x,6);
            level7.addWall(x,20);

        }

        for(int y=6;y<=20;y++){

            level7.addWall(12,y);
            level7.addWall(28,y);

        }

        levels.add(level7);


        // LEVEL 8


        Level level8 = new Level(
                8,
                10,
                60_000_000
        );

        for(int x=6;x<=34;x+=4){

            for(int y=5;y<=20;y++){

                level8.addWall(x,y);

            }

        }

        levels.add(level8);


        // LEVEL 9


        Level level9 = new Level(
                9,
                10,
                50_000_000
        );

        for(int y=4;y<=22;y+=4){

            for(int x=6;x<=34;x++){

                level9.addWall(x,y);

            }

        }

        levels.add(level9);


        // LEVEL 10


        Level level10 = new Level(
                10,
                10,
                40_000_000
        );

        for(int x=6;x<=34;x++){

            if(x!=20){

                level10.addWall(x,6);
                level10.addWall(x,20);

            }

        }

        for(int y=6;y<=20;y++){

            if(y!=13){

                level10.addWall(10,y);
                level10.addWall(30,y);

            }

        }

        levels.add(level10);

    }

    public Level getLevel(int levelNumber){

        return levels.get(levelNumber-1);

    }

    public int getLevelCount(){

        return levels.size();

    }

}
package com.anushka.snakegame.game;

import java.util.LinkedList;

public class Snake {

    private final LinkedList<Segment> body;
    private Direction direction = Direction.RIGHT;

    public Snake() {

        body = new LinkedList<>();

        body.add(new Segment(10, 10));
        body.add(new Segment(9, 10));
        body.add(new Segment(8, 10));
    }




    public LinkedList<Segment> getBody() {
        return body;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }


    public void moveTo(int newX, int newY, boolean grow) {

        body.addFirst(new Segment(newX, newY));

        if (!grow) {
            body.removeLast();
        }
    }


    public boolean hitItself() {

        Segment head = body.getFirst();

        for (int i = 1; i < body.size(); i++) {

            Segment segment = body.get(i);

            if (head.x == segment.x && head.y == segment.y) {
                return true;
            }
        }

        return false;
    }


    public boolean occupies(int x, int y) {

        for (Segment segment : body) {

            if (segment.x == x && segment.y == y) {
                return true;
            }
        }

        return false;
    }
    public void reset() {

        body.clear();

        body.add(new Segment(10, 10));
        body.add(new Segment(9, 10));
        body.add(new Segment(8, 10));

        direction = Direction.RIGHT;
    }

    public static class Segment {

        public int x;
        public int y;

        public Segment(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
}
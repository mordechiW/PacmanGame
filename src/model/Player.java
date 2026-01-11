package model;

import controller.Direction;
import controller.Title;

public class Player {
    private int x, y;
    private final int size = 23;
    private final int tileSize;
    private Direction direction;
    private Title title;

    public Player(Title title, GameState gameState) {
        this.title = title;
        this.tileSize = gameState.getTilsize();
        this.x = title.sx * tileSize;
        this.y = title.sy * tileSize;

    }

    public Title getTitle() {
        return title;
    }

    public void setTitle(Title title) {
        this.title = title;
    }

    public Direction getDirection() {
        if (direction == null) return Direction.NONE;
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }
    public int getSize() {
        return size;
    }

    public int getXTile() {
        return x / tileSize;
    }

    public int getYTile() {
        return y / tileSize;
    }

    public void setTile(int nx, int ny){
        x = nx * tileSize;
        y = ny * tileSize;
    }
}




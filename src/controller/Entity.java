package controller;

import model.GameState;
import model.Player;

public abstract class Entity {
    protected Player player;
    protected GameState gameState;
    protected TileManager tileManager;
    protected int speed = 2;
    protected Direction requestedDirection = Direction.NONE;
    protected Direction currentDirection = Direction.NONE;
    protected Title title;
    protected int tileSize;
    protected int screenWidth;
    protected int screenHeigth;


    public Entity(GameState gameState, Player player,TileManager tileManager, Title title) {
        this.gameState = gameState;
        this.player = player;
        this.tileManager = tileManager;
        this.title = title;
        this.tileSize = gameState.getTilsize();
        this.screenWidth = tileSize * gameState.getGameWidth();
        this.screenHeigth = tileSize * gameState.getGameHeigth();
    }

    public abstract void update();

    protected void moveToDirection(Direction dir) {
        requestedDirection = dir;
        if (canMove(requestedDirection, player.getSize())) {
            currentDirection = requestedDirection;
        }
            move(currentDirection);
            player.setDirection(currentDirection);

        }

    protected void move(Direction dir) {
        if (!canMove(dir,  player.getSize())) return;
        int x = player.getX();
        int y = player.getY();

        switch (dir) {
            case UP -> y -= speed;
            case DOWN -> y += speed;
            case LEFT -> x = (x - speed + screenWidth) % screenWidth;
            case RIGHT -> x = (x + speed + screenWidth) % screenWidth;
            case NONE -> {}
        }

        player.setX(x);
        player.setY(y);
    }

    private boolean canMove(Direction dir, int size) {
        int x = player.getX();
        int y = player.getY();

        int tileX = x / tileSize;
        int tileY = y / tileSize;
        int tileX2 = (x + size - 1) / tileSize;
        int tileY2 = (y + size - 1) / tileSize;

        int nextXLeft = (x - speed) / tileSize;
        int nextXRight = (x + speed + size - 1) / tileSize;
        if (nextXRight >= screenWidth / tileSize) {
            nextXRight = 0;
        }
        int nextYUp = (y - speed) / tileSize;
        int nextYDown = (y + speed + size - 1) / tileSize;

        return switch (dir) {
            case UP -> tileManager.getTileAt(tileX, nextYUp)< 1 &&
                    tileManager.getTileAt(tileX2, nextYUp)< 1;
            case DOWN -> tileManager.getTileAt(tileX, nextYDown)< 1 &&
                    tileManager.getTileAt(tileX2, nextYDown)< 1;
            case LEFT -> tileManager.getTileAt(nextXLeft, tileY)< 1 &&
                    tileManager.getTileAt(nextXLeft, tileY2)< 1;
            case RIGHT -> tileManager.getTileAt(nextXRight, tileY)< 1 &&
                    tileManager.getTileAt(nextXRight, tileY2)< 1;
            default -> false;
        };
    }
}
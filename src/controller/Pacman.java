package controller;

import model.GameState;
import model.Player;

public class Pacman extends Entity {
    private KeyHandler keyHandler;


    public Pacman(GameState gameState, Player player, KeyHandler keyHandler, TileManager tileManager, Title title) {
        super(gameState, player, tileManager, title);
        this.keyHandler = keyHandler;
        player.setTitle(title);
    }

    @Override
    public void update() {
        Direction dir = keyHandler.getDirection();
        moveToDirection(dir);


    }
}
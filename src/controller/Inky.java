package controller;

import model.GameState;
import model.Player;

public class Inky extends Ghost {
    private Pacman pacman;
    private Blinky blinky;

    public Inky(GameState gameState, Player player, Pacman pacman, Blinky blinky, TileManager tileManager, Title title) {
        super(gameState, player, tileManager, title);
        this.pacman = pacman;
        this.blinky = blinky;
        player.setTitle(title);
    }

    @Override
    public void update() {
        super.update();
    }

    protected void targetToChase(){
        Direction dir = pacman.player.getDirection();
        int px = pacman.player.getXTile() + dir.dx * 2;
        int py = pacman.player.getYTile() + dir.dy * 2;

        int bx = blinky.player.getXTile();
        int by = blinky.player.getYTile();

        int vectorX = px - bx;
        int vectorY = py - by;

        targetX = bx + vectorX * 2;
        targetY = by + vectorY * 2;

    }
}

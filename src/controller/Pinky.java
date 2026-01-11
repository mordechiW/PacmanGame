package controller;

import model.GameState;
import model.Player;

public class Pinky extends Ghost {
    private Pacman pacman;

    public Pinky(GameState gameState, Player player, Pacman pacman, TileManager tileManager, Title title) {
        super(gameState, player, tileManager, title);
        this.pacman = pacman;
        player.setTitle(title);
    }

    @Override
    public void update() {
        super.update();
    }

    protected void targetToChase(){
        Direction dir = pacman.player.getDirection();

        targetX = pacman.player.getXTile() + dir.dx * 4;
        targetY = pacman.player.getYTile() + dir.dy * 4;

    }
}

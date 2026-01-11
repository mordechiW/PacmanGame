package controller;

import model.GameState;
import model.Player;

public class Clyde extends Ghost {
    private Pacman pacman;

    public Clyde(GameState gameState, Player player, Pacman pacman, TileManager tileManager, Title title) {
        super(gameState, player,tileManager, title);
        this.pacman = pacman;
        player.setTitle(title);
    }

    @Override
    public void update() {
        super.update();
    }
    protected void targetToChase(){
        int pacX = pacman.player.getXTile();
        int pacY = pacman.player.getYTile();

        int ghostX = player.getXTile();
        int ghostY = player.getYTile();

        double distance = Math.hypot(pacX - ghostX, pacY - ghostY);

        if (distance > 4) {
            targetX = pacX;
            targetY = pacY;
        } else {
            targetX = 18;
            targetY = 23;
        }

    }
}

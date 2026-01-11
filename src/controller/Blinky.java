package controller;

import model.GameState;
import model.Player;


public class Blinky extends Ghost {
    private Pacman pacman;

    public Blinky(GameState gameState, Player player, Pacman pacman, TileManager tileManager, Title title) {
        super(gameState, player,tileManager, title);
        this.pacman = pacman;
        player.setTitle(title);
    }
    @Override
    public void update() {
        super.update();
    }
    protected void targetToChase(){
        targetX = pacman.player.getXTile();
        targetY = pacman.player.getYTile();

        }
      


        }


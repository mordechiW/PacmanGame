package controller;

import model.GameState;
import java.util.ArrayList;
import java.util.List;

public class GhostManager {
    @SuppressWarnings("unused")
    private final Pacman pacman;
    private final List<Ghost> ghosts;
    @SuppressWarnings("unused")
    private final GameState gameState;
    private GameManager gameManager;

    private int[] releaseThresholds = {0, 80, 120, 200};
    @SuppressWarnings("unused")
    private final int SCATTER_DURATION = 3000; 

    public void setGameManager(GameManager gameManager) {
        this.gameManager = gameManager;
    }

    public GhostManager(GameState gameState, Pacman pacman, Ghost... ghosts) {
        this.pacman = pacman;
        this.ghosts = new ArrayList<>();
        this.gameState = gameState;
        for (Ghost g : ghosts) {
            this.ghosts.add(g);
            g.setGhostStata(GhostStata.HOME);
        }
    }

    public void update() {
        int score = gameManager.getScore();

        for (int i = 0; i < ghosts.size(); i++) {
            Ghost g = ghosts.get(i);
            GhostStata state = g.getGhostStata();

            switch (state) {
                case HOME -> {
                    if (score >= releaseThresholds[i]) {
                        g.setGhostStata(GhostStata.EXIT);
                    }
                }
                case EXIT -> {
                    if (g.player.getYTile() != g.title.sy && g.player.getYTile() != g.title.sy - 1
                            && g.player.getYTile() != g.title.sy - 2) {
                        g.setGhostStata(GhostStata.SCATTER);
                        g.startScatterTimer();
                    }
                }
                case SCATTER -> {
                    if (g.isScatterTimeOver()) {
                        g.setGhostStata(GhostStata.CHASE);
                    }
                }
                case CHASE -> {
    
                boolean isInGhostHouseY = (g.player.getYTile() >= g.title.sy - 2 && g.player.getYTile() <= g.title.sy);
                boolean isInGhostHouseX = (g.player.getXTile() >= g.title.sx - 1 && g.player.getXTile() <= g.title.sx + 1);

                  if (isInGhostHouseY && isInGhostHouseX) {
                  g.setGhostStata(GhostStata.EXIT);
                 }
                }
                case FRIGHTRNED -> {

                }

            }
        }
    }

    public void reset() {
        for (Ghost g : ghosts) {
            g.setGhostStata(GhostStata.HOME);
        }

    }
}

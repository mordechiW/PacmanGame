package controller;

import model.GameState;

import java.util.List;

public class GameManager {

    public final GameState gameState;
    public final Pacman pacman;
    private final List<Ghost> ghosts;
    private  GhostManager ghostManager;

    private int lives = 3;
    private int score = 0;

    private boolean gameOver = false;
    private long frightenedStartTime;
    private final int FRIGHTENED_DURATION = 6000;

    public GameManager(GameState gameState, Pacman pacman, List<Ghost> ghosts) {
        this.gameState = gameState;
        this.pacman = pacman;
        this.ghosts = ghosts;
    }
    public void setGhostManager(GhostManager ghostManager){
        this.ghostManager = ghostManager;
    }

    public void update() {
        pacmanEating();
        checkCollisions();
        updateFrightenedMode();
        gameState.setLives(lives);
        gameState.setScore(score);
    }

    private void pacmanEating() {
        if (gameState.getFood()[pacman.player.getXTile()][pacman.player.getYTile()] == 1) {
            gameState.getFood()[pacman.player.getXTile()][pacman.player.getYTile()] = 0;
            eatPellet();
        }
    }

    private void checkCollisions() {
        for (Ghost ghost : ghosts) {
            if (ghost.player.getXTile() == pacman.player.getXTile() &&
                    ghost.player.getYTile() == pacman.player.getYTile()) {

                switch (ghost.getGhostStata()) {
                    case CHASE, SCATTER, EXIT -> pacmanDied();
                    case FRIGHTRNED -> ghostEaten(ghost);
                    case HOME -> {}
                }
            }
        }
    }

    private void pacmanDied() {
        lives--;
        if (lives <= 0) {
            gameOver = true;
            System.out.println("Game Over!");
            gameState.setGameOver(true);
        } else {
            System.out.println("Pacman Died! Resetting...");
            resetRound();
        }
    }

    private void ghostEaten(Ghost ghost) {
        score += 200;
        ghost.setGhostStata(GhostStata.HOME);
        ghost.player.setTile(ghost.title.sx, ghost.title.sy);
    }

    private void resetRound() {
        pacman.player.setTile(pacman.title.sx, pacman.title.sy);
        for (Ghost g : ghosts) {
            g.setGhostStata(GhostStata.HOME);
            g.player.setTile(g.title.sx, g.title.sy);
        }
        ghostManager.reset();
    }

    public void eatPellet() {
        score += 10;
    }

    public void eatPowerPellet() {
        score += 50;
        frightenedStartTime = System.currentTimeMillis();
        for (Ghost g : ghosts) {
            if (g.getGhostStata() != GhostStata.HOME && g.getGhostStata() != GhostStata.EXIT) {
                g.setGhostStata(GhostStata.FRIGHTRNED);
                g.player.setTitle(Title.FRIGHTRNED);
            }
        }
    }

    private void updateFrightenedMode() {
        if (System.currentTimeMillis() - frightenedStartTime > FRIGHTENED_DURATION) {
            for (Ghost g : ghosts) {
                if (g.getGhostStata() == GhostStata.FRIGHTRNED) {
                    g.setGhostStata(GhostStata.CHASE);
                    g.player.setTitle(g.title);
                }
            }
        }
    }

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }

    public boolean isGameOver() {
        return gameOver;
    }
}

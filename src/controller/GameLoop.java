package controller;

import model.GameState;
import view.GamePanel;

import java.util.List;

public class GameLoop implements Runnable {

    private final GamePanel gamePanel;
    private final Entity[] entities;
    private final int FPS = 60;
    private Thread gameThread;
    private GhostManager ghostManager;
    private GameManager gameManager;
    private SpecialManager specialManager;

    private boolean gameStarted = false;

    public void startGame() {
        this.gameStarted = true;
    }


    public GameLoop(GamePanel gamePanel, GameState gameState, KeyHandler keyHandler, TileManager tileManager) {
        this.gamePanel = gamePanel;


        Pacman pacman = new Pacman(gameState, gameState.players[0], keyHandler, tileManager, Title.PACMAN);
        Blinky blinky = new Blinky(gameState, gameState.players[1], pacman, tileManager, Title.BLINKY);
        Pinky pinky = new Pinky(gameState, gameState.players[2], pacman, tileManager, Title.PINKY);
        Inky inky = new Inky(gameState, gameState.players[3], pacman, blinky, tileManager, Title.INKY);
        Clyde clyde = new Clyde(gameState, gameState.players[4], pacman, tileManager, Title.CLYDE);

        this.entities = new Entity[] { pacman, blinky, pinky, inky, clyde};
        List<Ghost> ghosts = List.of(blinky, pinky, inky, clyde);
        this.gameManager = new GameManager(gameState, pacman, ghosts);
        this.ghostManager = new GhostManager(gameState, pacman, blinky, pinky, inky, clyde);
        gameManager.setGhostManager(ghostManager);
        ghostManager.setGameManager(gameManager);
        this.specialManager = new SpecialManager(gameManager);


    }

    public void start() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        double drawInterval = 1_000_000_000.0 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();

        while (gameThread != null) {
            long currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                gamePanel.repaint();
                delta--;
            }
        }
    }

    private void update() {

        if (!gameStarted) return;
        if (gameManager.isGameOver()) return;

        gameManager.update();
        gamePanel.setGameOver(gameManager.isGameOver());
        ghostManager.update();
        specialManager.update();
        for (Entity e : entities) {
            e.update();
        }
    }


    public GhostManager getGhostManager() {
        return ghostManager;
    }

    public void setGhostManager(GhostManager ghostManager) {
        this.ghostManager = ghostManager;
    }
}

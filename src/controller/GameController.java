package controller;

import model.GameState;
import view.Assets;
import view.GamePanel;

import javax.swing.*;

public class GameController {

    private final GamePanel gamePanel;
    private final GameLoop gameLoop;

    public GameController() {
        Assets.load();

        KeyHandler keyHandler = new KeyHandler();
        TileManager tileManager = new TileManager();
        GameState gameState = new GameState(tileManager.getMapData(), tileManager.getFood());
        this.gamePanel = new GamePanel(gameState);
        this.gamePanel.addKeyListener(keyHandler);

        this.gameLoop = new GameLoop(gamePanel, gameState, keyHandler, tileManager);
        gamePanel.setGameLoop(gameLoop);

        createWindow();
    }

    private void createWindow() {
        JFrame window = new JFrame("Pacman");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.add(gamePanel);
        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }

    public void startGame() {
        gameLoop.start();
    }
}
package view;

import controller.GameLoop;
import model.GameState;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GamePanel extends JPanel { ;

    public int maxScreenCol;
    public int maxScreenRow;
    public int screenWidth;
    public int screenHeight;


    private final TileRenderer tileRenderer;
    private final EntityRenderer entityRenderer;
    private final GameState gameState;

    private boolean startScreen = true;
    private boolean gameOver = false;

    private GameLoop gameLoop;

    public void setGameLoop(GameLoop gameLoop) {
        this.gameLoop = gameLoop;
    }

    public GamePanel(GameState gameState) {
        this.gameState = gameState;

        this.maxScreenCol = gameState.getGameWidth();
        this.maxScreenRow = gameState.getGameHeigth();

        this.screenWidth = gameState.getTilsize() * maxScreenCol;
        this.screenHeight = gameState.getTilsize() * maxScreenRow;

        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.setFocusable(true);

        this.tileRenderer = new TileRenderer(gameState);
        this.entityRenderer = new EntityRenderer(gameState.players);
        this.setGameOver(gameState.isGameOver());

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (startScreen) {
                    startScreen = false;
                    if (gameLoop != null) {
                        gameLoop.startGame();
                    }
                    repaint();
                }
                if (gameOver && e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    System.exit(0);
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        if (startScreen) {
            showStartScreen(g2);
        } else if (gameOver) {
            showGameOver(g2);
        } else {
            tileRenderer.draw(g2);
            entityRenderer.draw(g2);
            drawScoreAndLives(g2);
        }

        g2.dispose();
    }

    private void showStartScreen(Graphics2D g2) {
        g2.drawImage(Assets.pacmanImages[3], screenWidth / 2, 100, null);
        g2.setColor(Color.YELLOW);
        g2.setFont(new Font("Arial", Font.BOLD, 45));
        drawCenteredString(g2, "פקמן!", screenHeight / 2 - 40);

        g2.setFont(new Font("Arial", Font.PLAIN, 20));
        drawCenteredString(g2, "הקש על כל מקש כדי להתחיל את המשחק", screenHeight / 2 + 20);
    }

    private void showGameOver(Graphics2D g2) {
        g2.setColor(Color.RED);
        g2.setFont(new Font("Arial", Font.BOLD, 36));
        drawCenteredString(g2, "GAME OVER", screenHeight / 2 - 20);

        g2.setFont(new Font("Arial", Font.PLAIN, 20));
        drawCenteredString(g2, "Press ESC to quit", screenHeight / 2 + 30);
    }

    private void drawScoreAndLives(Graphics2D g2) {
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString(gameState.getScore() + " נקודות!  ", 360, screenHeight - 11);
    }

    private void drawCenteredString(Graphics2D g2, String text, int y) {
        FontMetrics fm = g2.getFontMetrics();
        int x = (screenWidth - fm.stringWidth(text)) / 2;
        g2.drawString(text, x, y);
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
        repaint();
    }

    public boolean isStartScreen() {
        return startScreen;
    }

    public void startGame() {
        this.startScreen = false;
        repaint();
    }
}

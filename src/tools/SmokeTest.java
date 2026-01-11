package tools;

import controller.*;
import model.GameState;
import javax.swing.SwingUtilities;

public class SmokeTest {
    public static void main(String[] args) throws Exception {
        final TileManager[] tileManager = new TileManager[1];
        final GameState[] gameState = new GameState[1];
        final KeyHandler[] keyHandler = new KeyHandler[1];
        final view.GamePanel[] panel = new view.GamePanel[1];
        final GameLoop[] loop = new GameLoop[1];

        
        SwingUtilities.invokeAndWait(() -> {
            tileManager[0] = new TileManager();
            gameState[0] = new GameState(tileManager[0].getMapData(), tileManager[0].getFood());
            keyHandler[0] = new KeyHandler();
            panel[0] = new view.GamePanel(gameState[0]);

            loop[0] = new GameLoop(panel[0], gameState[0], keyHandler[0], tileManager[0]);
            
            loop[0].start();
            loop[0].startGame();
        });

       
        Thread.sleep(500);
        System.out.println("SmokeTest finished — no uncaught exceptions so far.");
        System.exit(0);
    }
}
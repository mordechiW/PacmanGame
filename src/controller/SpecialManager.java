package controller;

import java.util.Iterator;
import java.util.Random;

public class SpecialManager {
    private GameManager gameManager;
    @SuppressWarnings("unused")
    private final Random rand = new Random();
    int c = 0;

    public SpecialManager(GameManager gameManager) {
        this.gameManager = gameManager;

        gameManager.gameState.getSpecials().add(Special.BIG1);
        gameManager.gameState.getSpecials().add(Special.BIG2);
        gameManager.gameState.getSpecials().add(Special.BIG3);
        gameManager.gameState.getSpecials().add(Special.BIG4);
    }

    public void update() {
         c ++;
        if (c == 300){
            gameManager.gameState.getSpecials().add(Special.CHERRY);
        }
        Iterator<Special> iter = gameManager.gameState.getSpecials().iterator();
        while (iter.hasNext()) {
            Special s = iter.next();
            if (gameManager.pacman.player.getXTile() == s.getSx() && gameManager.pacman.player.getYTile() == s.getSy()) {
                iter.remove();

                if (s.getType() == 0) {
                    gameManager.eatPowerPellet();
                }
            }
        }
    }

//    public void trySpawnRandomFruit(int gameTick) {
//        if (gameTick % 500 == 0 && rand.nextDouble() < 0.3) {
//            Special[] fruits = { Special.CHERRY, Special.STRAWBERRY, Special.ORANGE, Special.APPLE };
//            Special randomFruit = fruits[rand.nextInt(fruits.length)];
//
//            // לא להוסיף פרי אם כבר קיים כזה מיקום
//            boolean alreadyExists = specials.stream()
//                    .anyMatch(s -> s.getSx() == randomFruit.getSx() && s.getSy() == randomFruit.getSy());
//            if (!alreadyExists) {
//                specials.add(randomFruit);
//            }
//        }
//    }
//
//    public List<Special> getSpecials() {
//        return specials;
//    }
}

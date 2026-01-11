package view;

import controller.Special;
import model.GameState;

import java.awt.*;
import java.awt.image.BufferedImage;

public class TileRenderer {
    GameState gameState;
    private final int tilSize;

    public TileRenderer(GameState gameState) {
        this.gameState = gameState;
        this.tilSize = gameState.getTilsize();
    }

    public void draw(Graphics2D g) {
        for (int x = 0; x < gameState.getGameWidth(); x++) {
            for (int y = 0; y < gameState.getGameHeigth(); y++) {
                int type = gameState.getMap()[x][y];
                BufferedImage imag = Assets.tileImages[type];
                g.drawImage(imag, x * tilSize, y * tilSize, null);
            }
        }
        for (int x = 0; x < gameState.getGameWidth(); x++) {
            for (int y = 0; y < gameState.getGameHeigth(); y++) {
                int type = gameState.getFood()[x][y];
                if (type == 0)continue;
                BufferedImage imag = Assets.tileImages[16];
                g.drawImage(imag, x * tilSize, y * tilSize, null);
            }
        }
        for (Special s : gameState.getSpecials()){
            BufferedImage imag = Assets.specialImages[s.getType()];
            g.drawImage(imag, s.getSx() * tilSize, s.getSy() * tilSize, null);


        }
        for (int i = 1; i <= gameState.getLives(); i++){
            BufferedImage image = Assets.pacmanImages[3];
            g.drawImage(image, i * tilSize, (tilSize * gameState.getGameHeigth()) - tilSize, null);
        }

    }
}
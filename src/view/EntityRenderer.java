package view;

import controller.Direction;
import controller.Title;
import model.Player;

import java.awt.*;
import java.awt.image.BufferedImage;

public class EntityRenderer {

    private Player[] players;
    private int animationCounter = 0;
    private final int ANIMATION_SPEED = 12;

    public EntityRenderer(Player[] players) {
        this.players = players;
    }

    public void draw(Graphics2D g) {
        animationCounter++;

        for (Player p : players) {
            Title t = p.getTitle();
            Direction direction = p.getDirection();
            BufferedImage[] animationFrames = chooseImages(direction, t);

            int frameIndex = (animationCounter / ANIMATION_SPEED) % 2;
            BufferedImage imageToDraw = animationFrames[frameIndex];

            g.drawImage(imageToDraw, p.getX(), p.getY(), null);
        }
    }

    private BufferedImage[] chooseImages(Direction d, Title t) {
        BufferedImage[] frames = new BufferedImage[2];

        switch (t) {
            case PACMAN -> {
                frames[0] = Assets.pacmanImages[0];
                frames[1] = Assets.pacmanImages[0];
                switch (d) {
                    case UP -> frames[1] = Assets.pacmanImages[1];
                    case DOWN -> frames[1] = Assets.pacmanImages[2];
                    case LEFT -> frames[1] = Assets.pacmanImages[3];
                    case RIGHT -> frames[1] = Assets.pacmanImages[4];
                    case NONE -> {}
                }
            }
            case BLINKY -> {
                frames[0] = Assets.ghostImages[0];
                frames[1] = Assets.ghostImages[1];
            }
            case PINKY -> {
                frames[0] = Assets.ghostImages[2];
                frames[1] = Assets.ghostImages[3];
            }
            case INKY -> {
                frames[0] = Assets.ghostImages[4];
                frames[1] = Assets.ghostImages[5];
            }
            case CLYDE -> {
                frames[0] = Assets.ghostImages[6];
                frames[1] = Assets.ghostImages[7];
            }
            case FRIGHTRNED -> {
                frames[0] = Assets.ghostImages[8];
                frames[1] = Assets.ghostImages[4];
            }

        }

        return frames;
    }
}

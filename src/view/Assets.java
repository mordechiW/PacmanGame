package view;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Assets {
    public static BufferedImage[] tileImages = new BufferedImage[20];
    public static BufferedImage[] pacmanImages = new BufferedImage[20];
    public static BufferedImage[] ghostImages = new BufferedImage[20];
    public static BufferedImage[] specialImages = new BufferedImage[20];


    public static void load() {
        String[] tileFileNames = {
                "floor.png", "wall1.png", "wall2.png", "wall3.png", "wall4.png",
                "wall5.png", "wall6.png", "wall7.png", "wall8.png", "wall9.png",
                "wall10.png", "wall11.png", "wall12.png", "wall13.png", "wall14.png",
                "floor.png", "food.png"
        };

        for (int i = 0; i < tileFileNames.length; i++) {
            try {
                tileImages[i] = ImageIO.read(new File("src/view/images/" + tileFileNames[i]));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        String[] pacmanFileNames = {"PACMAN.png", "PACMANUP2.png",
                "PACMANDOWN2.png",  "PACMANLEFT2.png", "PACMANRIGHT2.png"};

        for (int i = 0; i < pacmanFileNames.length; i++) {
            try {
                pacmanImages[i] = ImageIO.read(new File("src/view/images/" + pacmanFileNames[i]));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        String[] ghostFileNames = {"blinky1.png",  "blinky3.png",
                "pinky1.png",  "pinky3.png", "inky1.png",  "inky3.png",
                "clyde1.png",  "clyde3.png", "frightened.png"};

        for (int i = 0; i < ghostFileNames.length; i++) {
            try {
                ghostImages[i] = ImageIO.read(new File("src/view/images/" + ghostFileNames[i]));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        String[] specialFileNames = {"bigfood1.png", "cherry.png"};

        for (int i = 0; i < specialFileNames.length; i++) {
            try {
                specialImages[i] = ImageIO.read(new File("src/view/images/" + specialFileNames[i]));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

}
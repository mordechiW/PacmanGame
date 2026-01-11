package model;

import controller.Special;
import controller.Title;

import java.util.ArrayList;
import java.util.List;

public class GameState {

    public Player[] players;
    private int[][] map;
    private int[][] food;
    private List<Special> specials;
    private int lives = 0;
    private int score = 0;
    boolean GameOver = false;
    private final int tilSize = 24;

    public boolean isGameOver() {
        return GameOver;
    }

    public void setGameOver(boolean ply) {
        GameOver = ply;
    }

    public GameState(int[][] map, int[][] food ) {
        this.map = map;
        this.food = food;
        players = new Player[5];
        players[0] = new Player(Title.PACMAN, this);
        players[1] = new Player(Title.BLINKY, this);
        players[2] = new Player(Title.PINKY, this);
        players[3] = new Player(Title.INKY, this);
        players[4] = new Player(Title.CLYDE, this);
        specials = new ArrayList<>();

    }

    public int[][] getFood() {
        return food;
    }

    public int[][] getMap() {
        return map;
    }
    public List<Special> getSpecials() {
        return specials;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getLives() {
        return lives;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }

    public int getGameWidth(){
        return map.length;
    }

    public int getGameHeigth(){
        return map[0].length;
    }

    public int getTilsize() {
        return tilSize;
    }
}
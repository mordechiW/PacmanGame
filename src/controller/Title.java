package controller;

public enum Title {
    PACMAN(9,13,9,13), BLINKY(1,1,7,10), PINKY(17,1,8,10),
    INKY(1,22,9,10), CLYDE(17,22,10,10), FRIGHTRNED(0,0,0,0);

    public final int tx, ty, sx, sy;

    Title(int tx, int ty, int sx, int sy){
        this.tx = tx;
        this.ty = ty;
        this.sx = sx;
        this.sy = sy;
    }
}

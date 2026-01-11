package controller;

public enum Special {
    BIG1(50,1,1,0),
    BIG2(50,17,1,0),
    BIG3(50,1,21,0),
    BIG4(50,17,21,0),
    CHERRY(100, 2,6,1),
    STRAWBERRY(300, 14,6,2),
    ORANGE(500, 4,19,3),
    APPLE(700, 13,17,4);

    private final int score;
    private final int sx;
    private final int sy;

    public int getScore() {
        return score;
    }

    public int getSx() {
        return sx;
    }

    public int getSy() {
        return sy;
    }

    public int getType() {
        return type;
    }

    private final int type;

    Special (int score, int sx, int sy, int type){
        this.score = score;
        this.sx = sx;
        this.sy = sy;
        this.type = type;
    }


}

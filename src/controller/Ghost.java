package controller;

import model.GameState;
import model.Player;

public abstract class Ghost extends Entity{

GhostStata ghostStata;
    public Ghost(GameState gameState, Player player,TileManager tileManager, Title title) {
        super(gameState, player,tileManager, title);

    }

    private long scatterStartTime;

    public void startScatterTimer() {
        scatterStartTime = System.currentTimeMillis();
    }

    public boolean isScatterTimeOver() {
        return System.currentTimeMillis() - scatterStartTime > 2000;
    }

    int targetX = 0;
    int targetY = 0;

    abstract void targetToChase();

    @Override
    public void update() {
        GhostStata g = this.getGhostStata();
        switch (g) {
            case HOME -> {
                targetX = title.sx;
                targetY = title.sy;
            }
            case EXIT -> {
                targetX = 9;
                targetY = 7;
            }
            case SCATTER -> {
                targetX = title.tx;
                targetY = title.ty;
            }
            case CHASE -> {
               targetToChase();
            }
            case FRIGHTRNED -> {
                player.setTitle(Title.FRIGHTRNED);
                targetX = this.title.tx;
                targetY = this.title.ty;

            }
        }

        Direction dir = calculateDirection(targetX, targetY);
        if (dir != null) {
            moveToDirection(dir);

        }

    }

    public GhostStata getGhostStata() {
        return ghostStata;
    }

    public void setGhostStata(GhostStata ghostStata) {
        this.ghostStata = ghostStata;
    }

    public Direction calculateDirection(int targetX, int targetY) {
        int startX = player.getXTile();
        int startY = player.getYTile();

        Direction bestDir = null;
        double minDistance = Double.MAX_VALUE;
        for (Direction dir : Direction.values()) {
            int nx = startX + dir.dx;
            int ny = startY + dir.dy;

            // Wrap around map edges using tile manager dimensions (avoid hardcoded values)
            if (nx < 0) nx = tileManager.getWidth() - 1;
            if (nx >= tileManager.getWidth()) nx = 0;
            if (ny < 0) ny = tileManager.getHeight() - 1;
            if (ny >= tileManager.getHeight()) ny = 0;

            if (dir == player.getDirection().opposite()
                    || tileManager.getTileAt(nx, ny) > 0 || dir == Direction.NONE)
                continue;
            double dist = Math.hypot(targetX - nx, targetY - ny);
            if (dist <= minDistance) {
                bestDir = dir;
                minDistance = dist;
            }
        }

        return bestDir;
    }




}

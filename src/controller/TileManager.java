package controller;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class TileManager {

    private int[][] mapData;
    private int[][] food;
    private int width;
    private int height;

    public TileManager() {
        loadMap();
    }

    public int[][] getFood() {
        return food;
    }

    public int[][] getMapData() {
        return mapData;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getTileAt(int tileX, int tileY) {
        return mapData[tileX][tileY];
    }

    private void loadMap() {
        try {
            InputStream is = getClass().getResourceAsStream("/controller/map");
            if (is == null) {
                // Fallback when running from IDE or from file system — resource may not be on classpath
                String path = System.getProperty("user.dir") + System.getProperty("file.separator") + "src" + System.getProperty("file.separator") + "controller" + System.getProperty("file.separator") + "map";
                is = new java.io.FileInputStream(path);
            }
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            List<int[]> rows = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null) {
                String[] numbers = line.trim().split("\\s+");
                int[] row = new int[numbers.length];
                for (int col = 0; col < numbers.length; col++) {
                    row[col] = Integer.parseInt(numbers[col]);
                }
                rows.add(row);
            }
            br.close();

            height = rows.size();
            width = rows.get(0).length;

            mapData = new int[width][height];
            food = new int[width][height];

            for (int r = 0; r < height; r++) {
                for (int c = 0; c < width; c++) {
                    mapData[c][r] = rows.get(r)[c];
                    food[c][r] = (mapData[c][r] == 0) ? 1 : 0;
                }
            }

        } catch (Exception e) {
            System.err.println("Failed to load map resource: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

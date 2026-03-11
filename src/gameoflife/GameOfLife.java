package gameoflife;

import java.util.concurrent.*;

public class GameOfLife {

    final LT input = new LT();

    final int gridSizeY = 51;
    final int gridSizeX = 80;

    int aliveCount = 0;
    int iteration = 0;

    int[][] grid = new int[gridSizeY][gridSizeX];
    int[][] nextGrid = new int[gridSizeY][gridSizeX];

    public static void main(String[] args) {
        (new GameOfLife()).init();
    }

    public void init() {
//        boat();
//        damn(25, 40);
        acorn(25, 40);

        for (int i = 1; i < gridSizeY; i++) {
            System.arraycopy(grid[i], 1, nextGrid[i], 1, gridSizeX - 1);
        }

        update();
    }

    void update() {
        ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();

        Runnable task = () -> {

            System.out.println("\nIteration: " + iteration + " Alive Cells: " + aliveCount);
            drawGrid();

            for (int i = 1; i < gridSizeY; i++) {
                for (int j = 1; j < gridSizeX; j++) {
                    rules(i, j);
                }
            }

            for (int i = 1; i < gridSizeY; i++) {
                System.arraycopy(nextGrid[i], 1, grid[i], 1, gridSizeX - 1);
            }

            iteration++;

//            System.out.print("\033[H\033[2J");
//            System.out.flush();
        };
        executor.scheduleAtFixedRate(task, 1000, 250, TimeUnit.MILLISECONDS);

        continueSim(executor);
    }

    void continueSim(ScheduledExecutorService executor) {
        executor.schedule(() -> {
            System.out.println("Continue Sim? (Y/N) ");
            String res = new String(input.llegirLiniaC());
            if (res.startsWith("y") || res.startsWith("Y")) {
                continueSim(executor);
            } else {
                System.out.println("Stopping...");
                executor.shutdown();
            }
        }, 30, TimeUnit.SECONDS);

    }

    void drawGrid() {
        System.out.println();
        for (int i = 0; i < gridSizeY; i++) {
            for (int j = 0; j < gridSizeX; j++) {
                System.out.print((grid[i][j] == 1 ? "▓" : "░") + " ");
            }
            System.out.println();
        }
    }

    void rules(int x, int y) {
        int cell = grid[x][y];
        int aliveCells = 0;

        for (int i = Math.max(x - 1, 0); i <= Math.min(x + 1, gridSizeY - 1); i++) {
            for (int j = Math.max(y - 1, 0); j <= Math.min(y + 1, gridSizeX - 1); j++) {
                if (grid[i][j] == 1) {
                    aliveCells++;
                }
            }
        }

        if (cell == 1) {
            aliveCells--;
            if (aliveCells >= 0 && aliveCells < 2) { // Solitud
                nextGrid[x][y] = 0;
                aliveCount--;
            }
            if (aliveCells >= 4) { // Overpopulation
                nextGrid[x][y] = 0;
                aliveCount--;
            }
        } else {
            if (aliveCells == 3) { // Populate
                nextGrid[x][y] = 1;
                aliveCount++;
            }
        }
    }

    void boat() {
        grid[10][6] = 1;
        grid[8][6] = 1;
        grid[8][8] = 1;
        grid[8][9] = 1;
        grid[8][10] = 1;
        grid[9][7] = 1;
        grid[10][8] = 1;
        grid[10][9] = 1;
        grid[11][9] = 1;
        grid[9][9] = 1;
        grid[7][9] = 1;
        grid[10][10] = 1;
        grid[9][11] = 1;
        grid[10][12] = 1;
        grid[8][12] = 1;
        aliveCount = 15;
    }

    void damn(int x, int y) { // 10
        grid[x][y] = 1;
        grid[x][y + 1] = 1;
        grid[x][y + 2] = 1;
        grid[x + 1][y - 1] = 1;
        grid[x + 1][y - 2] = 1;
        grid[x][y - 3] = 1;
        grid[x - 1][y - 1] = 1;
        grid[x - 1][y - 2] = 1;
        grid[x][y - 3] = 1;
        aliveCount += 9;
    }

    void smth() {
        grid[10][10] = 1;
        grid[9][10] = 1;
        grid[11][10] = 1;
        grid[10][11] = 1;
        grid[9][11] = 1;
        grid[11][11] = 1;
        grid[9][9] = 1;
        grid[11][9] = 1;
        aliveCount += 8;
    }

    void acorn(int x, int y) {
        grid[x + 2][y] = 1;
        grid[x + 2][y + 1] = 1;
        grid[x + 2][y + 4] = 1;
        grid[x + 2][y + 5] = 1;
        grid[x + 2][y + 6] = 1;
        grid[x][y + 1] = 1;
        grid[x + 1][y + 3] = 1;
        aliveCount += 7;
    }
}

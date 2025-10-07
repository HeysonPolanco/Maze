package hellofx;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;

public class MazeController {
    private Canvas canvas;
    private GraphicsContext gc;
    private int[][] maze;
    private int playerX, playerY;
    private int exitX, exitY;
    private int level;
    private Color levelColor;
    private boolean levelComplete = false;
    private final int CELL_SIZE = 25;
    private final int MAZE_WIDTH = 31;
    private final int MAZE_HEIGHT = 21;
    private final int WALL = 1;
    private final int PATH = 0;
    private final int PLAYER = 2;
    private final int EXIT = 3;
    
    public MazeController(int level, Color levelColor) {
        this.level = level;
        this.levelColor = levelColor;
        this.canvas = new Canvas(MAZE_WIDTH * CELL_SIZE, MAZE_HEIGHT * CELL_SIZE);
        this.gc = canvas.getGraphicsContext2D();
        
        generateMaze();
        render();
    }
    private void generateMaze() {
        maze = new int[MAZE_HEIGHT][MAZE_WIDTH];
        for (int y = 0; y < MAZE_HEIGHT; y++) {
            for (int x = 0; x < MAZE_WIDTH; x++) {
                maze[y][x] = WALL;
            }
        }
        switch (level) {
            case 0:
                generateTutorialMaze();
                break;
            case 1:
                generateBlueMaze();
                break;
            case 2:
                generateGreenMaze();
                break;
            case 3:
                generateYellowMaze();
                break;
            case 4:
                generateRedMaze();
                break;
        }
        playerX = 1;
        playerY = 1;
        maze[playerY][playerX] = PATH;

        exitX = MAZE_WIDTH - 2;
        exitY = MAZE_HEIGHT - 2;
        maze[exitY][exitX] = EXIT;
    }
    private void generateTutorialMaze() {
        createPath(1, 1, 6, 1);
        createPath(6, 1, 6, 14);
        createPath(6, 14, 29, 19);
        createPath(29, 14, 6, 14);
        createPath(13, 3, 3, 4);
        createPath(3, 2, 3, 2);
        createPath(13, 4, 13, 14);
        createPath(29, 14, 29, 19);
    }
    private void generateBlueMaze() {
        createPath(1, 1, 4, 1);
        createPath(4, 1, 4, 4);
        createPath(4, 4, 8, 4);
        createPath(8, 4, 8, 2);
        createPath(8, 2, 12, 2);
        createPath(12, 2, 12, 6);
        createPath(12, 6, 10, 6);
        createPath(10, 6, 10, 10);
        createPath(10, 10, 14, 10);
        createPath(14, 10, 14, 14);
        createPath(14, 14, 18, 14);
        createPath(18, 14, 22, 14);
        createPath(22, 14, 26, 14);
        createPath(26, 14, 26, 17);
        createPath(26, 17, 29, 17);
        createPath(29, 17, 29, 19);
        createPath(4, 2, 6, 2);
        createPath(8, 6, 12, 6);
        createPath(14, 12, 18, 12);
        createPath(18, 14, 18, 10);
        createPath(22, 14, 22, 18);
        createPath(26, 14, 29, 14);
        createPath(24, 14, 24, 12);
        createPath(29, 17, 29, 15);
    }
    private void generateGreenMaze() {
        createPath(1, 1, 2, 1);
        createPath(2, 1, 2, 4);
        createPath(2, 4, 6, 4);
        createPath(6, 4, 6, 1);
        createPath(6, 1, 10, 1);
        createPath(10, 1, 10, 6);
        createPath(10, 6, 14, 6);
        createPath(14, 6, 14, 2);
        createPath(14, 2, 18, 2);
        createPath(18, 2, 18, 8);
        createPath(18, 8, 22, 8);
        createPath(22, 8, 22, 4);
        createPath(22, 4, 26, 4);
        createPath(26, 4, 26, 10);
        createPath(26, 10, MAZE_WIDTH - 2, 10);
        createPath(MAZE_WIDTH - 2, 10, MAZE_WIDTH - 2, 13);
        createPath(MAZE_WIDTH - 2, 13, 27, 13);
        createPath(27, 13, 27, 16);
        createPath(27, 16, 23, 16);
        createPath(23, 16, 23, MAZE_HEIGHT - 2);
        createPath(23, MAZE_HEIGHT - 2, MAZE_WIDTH - 2, MAZE_HEIGHT - 2);
        createPath(4, 1, 4, 3);
        createPath(8, 1, 8, 3);
        createPath(12, 6, 12, 9);
        createPath(16, 2, 16, 5);
        createPath(20, 8, 20, 11);
        createPath(24, 4, 24, 7);
        createPath(28, 10, 28, 12);
        createPath(25, 13, 25, 15);
        createPath(21, 16, 21, 18);
        createPath(2, 7, 2, 10);
        createPath(6, 7, 6, 11);
        createPath(10, 9, 10, 13);
        createPath(14, 9, 14, 12);
        createPath(18, 11, 18, 15);
        createPath(22, 11, 22, 14);
        createPath(4, 4, 4, 7);
        createPath(8, 6, 8, 9);
        createPath(12, 2, 12, 4);
        createPath(16, 8, 16, 11);
        createPath(20, 4, 20, 6);
        createPath(4, 7, 11, 7);
        createPath(27, 16, 23, 16);
        createPath(18, 2, 18, 10);
        createPath(22, 2, 22, 16);
        createPath(10, 13, 22, 13);
        createPath(10, 8, 14, 9);
        createPath(19, 5, 20, 5);
        createPath(5, 1, 5, 6);
        createPath(9, 3, 9, 4);
    }
    private void generateYellowMaze() {
        createPath(1, 1, 6, 1);
        createPath(6, 1, 6, 8);
        createPath(6, 8, 14, 8);
        createPath(14, 8, 14, 3);
        createPath(14, 3, 22, 3);
        createPath(22, 3, 22, 10);
        createPath(22, 10, 28, 10);
        createPath(28, 10, 28, 17);
        createPath(28, 17, 25, 17);
        createPath(25, 17, 25, 19);
        createPath(25, 19, 30, 19);
        createPath(30, 19, 30, 20);
        createPath(3, 1, 3, 5);
        createPath(3, 5, 1, 5);
        createPath(1, 5, 1, 8);
        createPath(1, 8, 4, 8);
        createPath(4, 8, 4, 6);
        createPath(10, 8, 10, 12);
        createPath(10, 12, 16, 12);
        createPath(16, 12, 16, 15);
        createPath(16, 15, 12, 15);
        createPath(12, 15, 12, 13);
        createPath(12, 13, 14, 13);
        createPath(25, 3, 25, 7);
        createPath(25, 7, 27, 7);
        createPath(27, 7, 27, 4);
        createPath(20, 17, 20, 14);
        createPath(20, 14, 18, 14);
        createPath(18, 14, 18, 16);
        createPath(18, 16, 16, 16);
        createPath(28, 17, 28, 19);
        createPath(28, 19, 27, 19);
        createPath(27, 19, 27, 18);
        createPath(6, 4, 9, 4);
        createPath(9, 4, 9, 6);
        createPath(9, 6, 7, 6);
        createPath(30, 18, 29, 18);
        createPath(29, 18, 29, 20);
        createPath(29, 20, 28, 20);
        createPath(20, 17, 23, 12);
        createPath(23, 12, 29, 12);
        createPath(22, 17, 22, 13);
    }
    private void generateRedMaze() {
       createPath(1, 1, 4, 1);
        createPath(4, 1, 4, 5);
        createPath(4, 5, 8, 5);
        createPath(8, 5, 8, 2);
        createPath(8, 2, 12, 2);
        createPath(12, 2, 12, 7);
        createPath(12, 7, 16, 7);
        createPath(16, 7, 16, 4);
        createPath(16, 4, 20, 4);
        createPath(20, 4, 20, 9);
        createPath(20, 9, 24, 9);
        createPath(24, 9, 24, 6);
        createPath(24, 6, 28, 6);
        createPath(28, 6, 28, 13);
        createPath(28, 13, 25, 13);
        createPath(25, 13, 25, 16);
        createPath(25, 16, 22, 16);
        createPath(22, 16, 22, MAZE_HEIGHT - 2);
        createPath(22, MAZE_HEIGHT - 2, MAZE_WIDTH - 2, MAZE_HEIGHT - 2);
        createPath(2, 1, 2, 6);
        createPath(2, 6, 5, 6);
        createPath(5, 6, 5, 3);
        createPath(6, 5, 6, 10);
        createPath(6, 10, 3, 10);
        createPath(3, 10, 3, 8);
        createPath(3, 8, 7, 8);
        createPath(10, 2, 10, 6);
        createPath(10, 6, 14, 6);
        createPath(14, 6, 14, 10);
        createPath(14, 10, 10, 10);
        createPath(10, 10, 10, 12);
        createPath(10, 12, 12, 12);
        createPath(18, 4, 18, 8);
        createPath(18, 8, 16, 8);
        createPath(16, 8, 16, 11);
        createPath(16, 11, 18, 11);
        createPath(26, 6, 26, 10);
        createPath(26, 10, 28, 10);
        createPath(28, 10, 28, 8);
        createPath(23, 13, 23, 17);
        createPath(23, 17, 20, 17);
        createPath(20, 17, 20, 15);
        createPath(20, 15, 18, 15);
        createPath(5, 3, 9, 3);
        createPath(9, 3, 9, 1);
        createPath(12, 12, 12, 15);
        createPath(12, 15, 8, 15);
        createPath(8, 15, 8, 12);
        createPath(8, 12, 6, 12);
        createPath(15, 11, 15, 14);
        createPath(15, 14, 18, 14);
        createPath(25, 16, 27, 16);
        createPath(27, 16, 27, 18);
        createPath(27, 18, 24, 18);
        createPath(1, 18, 4, 18);
        createPath(4, 18, 4, 15);
        createPath(4, 15, 1, 15);
        createPath(4, 15, 7, 19);
        createPath(3, 15, 15, 15);
        createPath(4, 17, 6, 18);
    }
    private void createPath(int x1, int y1, int x2, int y2) {
        if (x1 == x2) {
            // Vertical path
            int startY = Math.min(y1, y2);
            int endY = Math.max(y1, y2);
            for (int y = startY; y <= endY; y++) {
                maze[y][x1] = PATH;
            }
        } else {
            // Horizontal path
            int startX = Math.min(x1, x2);
            int endX = Math.max(x1, x2);
            for (int x = startX; x <= endX; x++) {
                maze[y1][x] = PATH;
            }
        }
    }
    public boolean handleKeyPress(KeyCode keyCode) {
        int newX = playerX;
        int newY = playerY;
        
        switch (keyCode) {
            case UP:
            case W:
                newY--;
                break;
            case DOWN:
            case S:
                newY++;
                break;
            case LEFT:
            case A:
                newX--;
                break;
            case RIGHT:
            case D:
                newX++;
                break;
            default:
                return false;
        }
        if (newX >= 0 && newX < MAZE_WIDTH && newY >= 0 && newY < MAZE_HEIGHT) {
            if (maze[newY][newX] != WALL) {
                playerX = newX;
                playerY = newY;
                
                if (playerX == exitX && playerY == exitY) {
                    levelComplete = true;
                }
                render();
                return true;
            }
        }
        return false;
    }
    private void render() {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        for (int y = 0; y < MAZE_HEIGHT; y++) {
            for (int x = 0; x < MAZE_WIDTH; x++) {
                double drawX = x * CELL_SIZE;
                double drawY = y * CELL_SIZE;
                switch (maze[y][x]) {
                    case WALL:
                        gc.setFill(Color.DARKGRAY);
                        gc.fillRect(drawX, drawY, CELL_SIZE, CELL_SIZE);
                        gc.setStroke(Color.BLACK);
                        gc.strokeRect(drawX, drawY, CELL_SIZE, CELL_SIZE);
                        break;
                    case PATH:
                        gc.setFill(levelColor);
                        gc.fillRect(drawX, drawY, CELL_SIZE, CELL_SIZE);
                        break;
                    case EXIT:
                        gc.setFill(levelColor);
                        gc.fillRect(drawX, drawY, CELL_SIZE, CELL_SIZE);
                        break;
                }
            }
        }
        double exitDrawX = exitX * CELL_SIZE;
        double exitDrawY = exitY * CELL_SIZE;
        gc.setFill(Color.GOLD);
        gc.fillRect(exitDrawX + 3, exitDrawY + 3, CELL_SIZE - 6, CELL_SIZE - 6);
        gc.setStroke(Color.ORANGE);
        gc.setLineWidth(2);
        gc.strokeRect(exitDrawX + 3, exitDrawY + 3, CELL_SIZE - 6, CELL_SIZE - 6);
        double playerDrawX = playerX * CELL_SIZE;
        double playerDrawY = playerY * CELL_SIZE;
        gc.setFill(Color.RED);
        gc.fillOval(playerDrawX + 3, playerDrawY + 3, CELL_SIZE - 6, CELL_SIZE - 6);
        gc.setStroke(Color.DARKRED);
        gc.setLineWidth(2);
        gc.strokeOval(playerDrawX + 3, playerDrawY + 3, CELL_SIZE - 6, CELL_SIZE - 6);
    }
    public Canvas getCanvas() {
        return canvas;
    }
    public boolean isLevelComplete() {
        return levelComplete;
    }
}

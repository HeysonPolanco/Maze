package hellofx;

import javafx.animation.*;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MazeGame extends Application {
    private Stage primaryStage;
    private Scene startMenuScene;
    private Scene gameScene;
    private Scene transitionScene;
    
    private MazeController mazeController;
    private GameTimer gameTimer;
    private int currentLevel = 0;
    
    // Level colors
    private final Color[] LEVEL_COLORS = {
        Color.WHITE,
        Color.LIGHTBLUE,
        Color.LIGHTGREEN,
        Color.LIGHTYELLOW,
        Color.LIGHTCORAL
    };
    
    private final String[] LEVEL_NAMES = {
        "Tutorial (come on man, this is too easy)",
        "Blue Maze",
        "Green Maze", 
        "Yellow Maze",
        "Red Maze"
    };
    
    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Maze Adventure");
        primaryStage.setResizable(false);
        
        createStartMenu();
        primaryStage.setScene(startMenuScene);
        primaryStage.show();
    }
    
    private void createStartMenu() {
        VBox menuLayout = new VBox(30);
        menuLayout.setAlignment(Pos.CENTER);
        menuLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #2c3e50, #34495e);");
        
        Label titleLabel = new Label("MAZE ADVENTURE");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 48));
        titleLabel.setTextFill(Color.GOLD);
        
        Label subtitleLabel = new Label("Navigate through the colorful mazes!");
        subtitleLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 18));
        subtitleLabel.setTextFill(Color.WHITE);
        
        Button startButton = new Button("START GAME");
        startButton.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        startButton.setPrefSize(200, 50);
        startButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-background-radius: 10;");
        startButton.setOnAction(e -> startGame());
        
        Button exitButton = new Button("EXIT");
        exitButton.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        exitButton.setPrefSize(150, 40);
        exitButton.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white; -fx-background-radius: 10;");
        exitButton.setOnAction(e -> primaryStage.close());
        
        menuLayout.getChildren().addAll(titleLabel, subtitleLabel, startButton, exitButton);
        startMenuScene = new Scene(menuLayout, 800, 600);
    }
    private void startGame() {
        currentLevel = 0;
        showTransition();
    }
    private void showTransition() {
        VBox transitionLayout = new VBox(50);
        transitionLayout.setAlignment(Pos.CENTER);
        transitionLayout.setStyle("-fx-background-color: black;");
        
        Label levelLabel = new Label("LEVEL " + (currentLevel + 1));
        levelLabel.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        levelLabel.setTextFill(Color.WHITE);
        
        Label nameLabel = new Label(LEVEL_NAMES[currentLevel]);
        nameLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 24));
        nameLabel.setTextFill(LEVEL_COLORS[currentLevel]);
        
        transitionLayout.getChildren().addAll(levelLabel, nameLabel);
        transitionScene = new Scene(transitionLayout, 800, 600);
        
        FadeTransition fadeIn = new FadeTransition(Duration.seconds(1), transitionLayout);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        
        FadeTransition fadeOut = new FadeTransition(Duration.seconds(1), transitionLayout);
        fadeOut.setFromValue(1);
        fadeOut.setToValue(0);
        fadeOut.setDelay(Duration.seconds(2));
        fadeOut.setOnFinished(e -> loadLevel());
        primaryStage.setScene(transitionScene);
        fadeIn.play();
        fadeOut.play();
    }
    private void loadLevel() {
        mazeController = new MazeController(currentLevel, LEVEL_COLORS[currentLevel]);
        gameTimer = new GameTimer();
        createGameScene();
        primaryStage.setScene(gameScene);
        gameTimer.start();
    }
    private void createGameScene() {
        BorderPane gameLayout = new BorderPane();
        HBox topPanel = new HBox(20);
        topPanel.setAlignment(Pos.CENTER);
        topPanel.setPadding(new javafx.geometry.Insets(10));
        topPanel.setStyle("-fx-background-color: #2c3e50;");
        Label levelInfoLabel = new Label(LEVEL_NAMES[currentLevel]);
        levelInfoLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        levelInfoLabel.setTextFill(Color.WHITE);
        Label timerLabel = gameTimer.getTimerLabel();
        timerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        timerLabel.setTextFill(Color.WHITE);
        topPanel.getChildren().addAll(levelInfoLabel, timerLabel);
        Canvas gameCanvas = mazeController.getCanvas();
        gameLayout.setTop(topPanel);
        gameLayout.setCenter(gameCanvas);
        gameScene = new Scene(gameLayout, 800, 650);
        gameScene.setOnKeyPressed(e -> {
            if (mazeController.handleKeyPress(e.getCode())) {
                if (mazeController.isLevelComplete()) {
                    gameTimer.stop();
                    nextLevel();
                }
            }
        });
        gameScene.getRoot().requestFocus();
    }
    private void nextLevel() {
        currentLevel++;
        if (currentLevel < LEVEL_COLORS.length) {
            showTransition();
        } else {
            showGameComplete();
        }
    }
    private void showGameComplete() {
        VBox completeLayout = new VBox(30);
        completeLayout.setAlignment(Pos.CENTER);
        completeLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #27ae60, #2ecc71);");
        Label congratsLabel = new Label("CONGRATULATIONS!");
        congratsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 48));
        congratsLabel.setTextFill(Color.WHITE);
        Label timeLabel = new Label("Total Time: " + gameTimer.getTotalTimeString());
        timeLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 24));
        timeLabel.setTextFill(Color.WHITE);
        Button playAgainButton = new Button("PLAY AGAIN");
        playAgainButton.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        playAgainButton.setPrefSize(200, 50);
        playAgainButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-background-radius: 10;");
        playAgainButton.setOnAction(e -> {
            gameTimer.reset();
            primaryStage.setScene(startMenuScene);
        });
        Button exitButton = new Button("EXIT");
        exitButton.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        exitButton.setPrefSize(150, 40);
        exitButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-background-radius: 10;");
        exitButton.setOnAction(e -> primaryStage.close());
        completeLayout.getChildren().addAll(congratsLabel, timeLabel, playAgainButton, exitButton);
        Scene completeScene = new Scene(completeLayout, 800, 600);
        primaryStage.setScene(completeScene);
    }
    public static void main(String[] args) {
        launch(args);
    }
}

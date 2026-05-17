package com.designpatterns.game.ui;

import com.designpatterns.game.singleton.GameManager;
import com.designpatterns.game.state.*;
import javafx.animation.AnimationTimer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Main Game Window UI - Modern Creative Design
 * Manages the overall game interface with enhanced visuals
 */
public class GameWindow {
    private static final Logger logger = LogManager.getLogger("com.designpatterns.game");
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;

    private GameManager gameManager;
    private GameCanvas gameCanvas;
    private Label scoreLabel;
    private Label livesLabel;
    private Label levelLabel;
    private Label titleLabel;
    private AnimationTimer gameLoop;

    public GameWindow() {
        this.gameManager = GameManager.getInstance();
        logger.info("GameWindow initialized");
    }

    public void show(Stage primaryStage) {
        primaryStage.setTitle("🎮 Design Patterns - Video Game 🎮");
        primaryStage.setWidth(WINDOW_WIDTH);
        primaryStage.setHeight(WINDOW_HEIGHT);

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background: linear-gradient(to bottom, #0f0f1e, #1a1a2e);");

        // Top Title Bar
        VBox titleBar = createTitleBar();
        root.setTop(titleBar);

        // Top HUD
        HBox hudBox = createHUD();
        root.setStyle(root.getStyle() + "-fx-border-color: #444444;");

        // Game Canvas
        gameCanvas = new GameCanvas(WINDOW_WIDTH, WINDOW_HEIGHT - 200);
        root.setCenter(gameCanvas);

        // Bottom Control Panel
        VBox bottomPanel = createBottomPanel(hudBox);
        root.setBottom(bottomPanel);

        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        primaryStage.setScene(scene);
        
        // Add keyboard event handler for snake control
        scene.setOnKeyPressed(this::handleKeyPress);
        
        primaryStage.show();
        scene.getRoot().requestFocus();

        startGameLoop();
        logger.info("Game window displayed with modern design");
    }

    private VBox createTitleBar() {
        VBox titleBar = new VBox();
        titleBar.setStyle("-fx-background: linear-gradient(to right, #1a1a2e, #16213e, #1a1a2e); -fx-border-color: #00ff88; -fx-border-width: 0 0 2 0;");
        titleBar.setPadding(new Insets(15));
        titleBar.setAlignment(Pos.CENTER);

        titleLabel = new Label("🎮 VIDEO GAME 🎮");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        titleLabel.setTextFill(Color.web("#00ff88"));
        titleLabel.setStyle("-fx-effect: dropshadow(gaussian, #00ff88, 10, 0.5, 0, 0);");

        titleBar.getChildren().add(titleLabel);
        return titleBar;
    }

    private HBox createHUD() {
        HBox hud = new HBox(40);
        hud.setPadding(new Insets(15));
        hud.setStyle("-fx-background: linear-gradient(to right, #0f0f1e, #1a1a2e); -fx-border-color: #00ff88; -fx-border-width: 1;");
        hud.setAlignment(Pos.CENTER_LEFT);

        // Score
        VBox scoreBox = createStatBox("SCORE", "0", Color.web("#00ff00"));
        
        // Lives
        VBox livesBox = createStatBox("LIVES", "3", Color.web("#ff0055"));
        
        // Level
        VBox levelBox = createStatBox("LEVEL", "1", Color.web("#ffff00"));

        scoreLabel = (Label) scoreBox.getChildren().get(1);
        livesLabel = (Label) livesBox.getChildren().get(1);
        levelLabel = (Label) levelBox.getChildren().get(1);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        hud.getChildren().addAll(scoreBox, livesBox, levelBox, spacer);
        return hud;
    }

    private VBox createStatBox(String label, String value, Color color) {
        VBox box = new VBox(5);
        box.setPadding(new Insets(10));
        box.setStyle("-fx-border-color: " + toHexString(color) + "; -fx-border-width: 2; -fx-border-radius: 5;");
        box.setAlignment(Pos.CENTER);

        Label labelText = new Label(label);
        labelText.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        labelText.setTextFill(color);

        Label valueText = new Label(value);
        valueText.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        valueText.setTextFill(color);
        valueText.setStyle("-fx-effect: dropshadow(gaussian, " + toHexString(color) + ", 5, 0.5, 0, 0);");

        box.getChildren().addAll(labelText, valueText);
        return box;
    }

    private VBox createBottomPanel(HBox hudBox) {
        VBox bottomPanel = new VBox(10);
        bottomPanel.setPadding(new Insets(15));
        bottomPanel.setStyle("-fx-background: linear-gradient(to top, #0f0f1e, #1a1a2e); -fx-border-color: #00ff88; -fx-border-width: 2 0 0 0;");
        HBox controlPanel = createControlPanel();
        bottomPanel.getChildren().add(controlPanel);

        return bottomPanel;
    }

    private HBox createControlPanel() {
        HBox panel = new HBox(15);
        panel.setPadding(new Insets(10));
        panel.setAlignment(Pos.CENTER);
        panel.setStyle("-fx-background-color: transparent;");

        Button startButton = createStyledButton("▶ START GAME", Color.web("#00ff00"));
        startButton.setOnAction(e -> startGame());

        Button pauseButton = createStyledButton("⏸ PAUSE", Color.web("#ffff00"));
        pauseButton.setOnAction(e -> pauseGame());

        Button resumeButton = createStyledButton("▶ RESUME", Color.web("#00ffff"));
        resumeButton.setOnAction(e -> resumeGame());

        Button playAgainButton = createStyledButton("⟳ PLAY AGAIN", Color.web("#00ff88"));
        playAgainButton.setOnAction(e -> {
            if (gameCanvas != null) {
                gameCanvas.resetGame();
            }
            startGame();
        });

        Button quitButton = createStyledButton("✕ QUIT", Color.web("#ff0055"));
        quitButton.setOnAction(e -> System.exit(0));

        // Player 1 controls (ZQSD)
        Label player1Label = new Label("Player 1 (ZQSD):");
        player1Label.setTextFill(Color.BLUE);
        player1Label.setStyle("-fx-font-weight: bold;");

        Button p1UpBtn = createArrowButton("↑", Color.BLUE);
        p1UpBtn.setOnAction(e -> gameCanvas.movePlayer1Up());

        Button p1DownBtn = createArrowButton("↓", Color.BLUE);
        p1DownBtn.setOnAction(e -> gameCanvas.movePlayer1Down());

        Button p1LeftBtn = createArrowButton("←", Color.BLUE);
        p1LeftBtn.setOnAction(e -> gameCanvas.movePlayer1Left());

        Button p1RightBtn = createArrowButton("→", Color.BLUE);
        p1RightBtn.setOnAction(e -> gameCanvas.movePlayer1Right());

        panel.getChildren().addAll(
            startButton, pauseButton, resumeButton, playAgainButton, quitButton,
            new Label(" | "),
            player1Label, p1UpBtn, p1DownBtn, p1LeftBtn, p1RightBtn
        );
        return panel;
    }

    private Button createStyledButton(String text, Color color) {
        Button button = new Button(text);
        String hexColor = toHexString(color);
        button.setStyle(
            "-fx-font-size: 14; " +
            "-fx-font-weight: bold; " +
            "-fx-padding: 12 25 12 25; " +
            "-fx-background-color: transparent; " +
            "-fx-text-fill: " + hexColor + "; " +
            "-fx-border-color: " + hexColor + "; " +
            "-fx-border-width: 2; " +
            "-fx-border-radius: 5; " +
            "-fx-cursor: hand;"
        );
        
        button.setOnMouseEntered(e -> button.setStyle(
            "-fx-font-size: 14; " +
            "-fx-font-weight: bold; " +
            "-fx-padding: 12 25 12 25; " +
            "-fx-background-color: " + hexColor + "22; " +
            "-fx-text-fill: " + hexColor + "; " +
            "-fx-border-color: " + hexColor + "; " +
            "-fx-border-width: 2; " +
            "-fx-border-radius: 5; " +
            "-fx-cursor: hand; " +
            "-fx-effect: dropshadow(gaussian, " + hexColor + ", 10, 0.5, 0, 0);"
        ));
        
        button.setOnMouseExited(e -> button.setStyle(
            "-fx-font-size: 14; " +
            "-fx-font-weight: bold; " +
            "-fx-padding: 12 25 12 25; " +
            "-fx-background-color: transparent; " +
            "-fx-text-fill: " + hexColor + "; " +
            "-fx-border-color: " + hexColor + "; " +
            "-fx-border-width: 2; " +
            "-fx-border-radius: 5; " +
            "-fx-cursor: hand;"
        ));
        
        return button;
    }

    private Button createArrowButton(String text, Color color) {
        Button button = new Button(text);
        String hexColor = toHexString(color);
        button.setStyle(
            "-fx-font-size: 18; " +
            "-fx-font-weight: bold; " +
            "-fx-padding: 8 12 8 12; " +
            "-fx-background-color: transparent; " +
            "-fx-text-fill: " + hexColor + "; " +
            "-fx-border-color: " + hexColor + "; " +
            "-fx-border-width: 2; " +
            "-fx-border-radius: 3; " +
            "-fx-cursor: hand;"
        );
        
        button.setOnMouseEntered(e -> button.setStyle(
            "-fx-font-size: 18; " +
            "-fx-font-weight: bold; " +
            "-fx-padding: 8 12 8 12; " +
            "-fx-background-color: " + hexColor + "33; " +
            "-fx-text-fill: " + hexColor + "; " +
            "-fx-border-color: " + hexColor + "; " +
            "-fx-border-width: 2; " +
            "-fx-border-radius: 3; " +
            "-fx-cursor: hand;"
        ));
        
        button.setOnMouseExited(e -> button.setStyle(
            "-fx-font-size: 18; " +
            "-fx-font-weight: bold; " +
            "-fx-padding: 8 12 8 12; " +
            "-fx-background-color: transparent; " +
            "-fx-text-fill: " + hexColor + "; " +
            "-fx-border-color: " + hexColor + "; " +
            "-fx-border-width: 2; " +
            "-fx-border-radius: 3; " +
            "-fx-cursor: hand;"
        ));
        
        return button;
    }

    private String toHexString(Color color) {
        return String.format("#%02X%02X%02X", 
            (int)(color.getRed() * 255),
            (int)(color.getGreen() * 255),
            (int)(color.getBlue() * 255));
    }

    private void startGameLoop() {
        gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                update();
                render();
            }
        };
        gameLoop.start();
    }

    private void update() {
        GameContext context = gameManager.getGameContext();
        context.update();
        updateHUD();
    }

    private void render() {
        gameCanvas.render(gameManager.getGameContext());
    }

    private void updateHUD() {
        GameContext context = gameManager.getGameContext();
        scoreLabel.setText("Score: " + context.getScore());
        livesLabel.setText("Lives: " + context.getLives());
        levelLabel.setText("Level: " + context.getLevel());
    }

    private void startGame() {
        GameContext context = gameManager.getGameContext();
        context.setState(new PlayingState());
        gameManager.startGame();
        logger.info("Game started from UI");
    }

    private void pauseGame() {
        GameContext context = gameManager.getGameContext();
        if (context.getCurrentState() instanceof PlayingState) {
            context.setState(new PauseState());
            gameManager.pauseGame();
            logger.info("Game paused from UI");
        }
    }

    private void resumeGame() {
        GameContext context = gameManager.getGameContext();
        if (context.getCurrentState() instanceof PauseState) {
            context.setState(new PlayingState());
            gameManager.resumeGame();
            logger.info("Game resumed from UI");
        }
    }

    private void handleKeyPress(KeyEvent event) {
        if (gameCanvas == null) return;
        
        switch (event.getCode()) {
            // Player 1 controls (ZQSD)
            case Z:
                gameCanvas.movePlayer1Up();
                break;
            case S:
                gameCanvas.movePlayer1Down();
                break;
            case Q:
                gameCanvas.movePlayer1Left();
                break;
            case D:
                gameCanvas.movePlayer1Right();
                break;
            default:
                break;
        }
    }
}

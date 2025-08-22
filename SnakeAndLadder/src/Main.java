import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.*;

public class Main extends Application {

    private Game game;
    private Label status;
    private Button dice;
    private Pane pane;
    private final int cell_size = 70;
    private Circle humanToken;
    private Circle computerToken;
    private final String save_game = "savegame.dat";


    @Override
    public void start(Stage primaryStage) {
        Player human = new HumanPlayer("Human");
        Player computer = new ComputerPlayer();
        game = new Game(human, computer);

        humanToken = new Circle(cell_size / 4, Color.GREY);
        computerToken = new Circle(cell_size / 4, Color.BROWN);

        pane = new Pane();
        pane.setMinSize(cell_size * 10, cell_size * 10);
        pane.setMaxSize(cell_size * 10, cell_size * 10);

        ImageView background = new ImageView(new Image(getClass().getResource("/picture.jpg").toExternalForm()));
        background.setFitWidth(cell_size * 10);
        background.setFitHeight(cell_size * 10);
        pane.getChildren().add(background);

        pane.getChildren().addAll(humanToken, computerToken);

        StackPane boradSegmentation = new StackPane(pane);
        boradSegmentation.setAlignment(Pos.CENTER);
        boradSegmentation.setPrefHeight(cell_size * 10);

        dice = new Button("Roll Dice");
        dice.setOnAction(e -> onRollDice());

        Button resetButton = new Button("Restart");
        resetButton.setOnAction(e -> resetGame());

        Button exitButton = new Button("Exit");
        exitButton.setOnAction(e -> Platform.exit());

        Button saveButton = new Button("Save");
        saveButton.setOnAction(e -> saveGame());

        exitButton.setBackground(new Background(new BackgroundFill(Color.web("#e74c3c"), null, null)));
        exitButton.setTextFill(Color.WHITE);

        saveButton.setBackground(new Background(new BackgroundFill(Color.web("#2ecc71"), null, null)));
        saveButton.setTextFill(Color.WHITE);

        resetButton.setBackground(new Background(new BackgroundFill(Color.web("#95a5a6"), null, null)));
        resetButton.setTextFill(Color.WHITE);

        HBox leftBox = new HBox(saveButton);
        leftBox.setAlignment(Pos.CENTER_LEFT);
        leftBox.setPrefWidth(200);

        HBox centerBox = new HBox(dice);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPrefWidth(200);

        HBox rightBox = new HBox(10, resetButton, exitButton);
        rightBox.setAlignment(Pos.CENTER_RIGHT);
        rightBox.setPrefWidth(200);

        HBox buttonBox = new HBox(30, leftBox, centerBox, rightBox);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPrefWidth(cell_size * 10);
        buttonBox.setAlignment(Pos.CENTER);

        status = new Label("Game started! Human goes first.");
        status.setTextFill(Color.WHITE);
        status.setFont(Font.font("System", FontWeight.BOLD, 12));



        VBox content = new VBox(10);
        content.setAlignment(Pos.CENTER);
        content.setFillWidth(true);
        content.getChildren().addAll(boradSegmentation, buttonBox, status);

        ImageView fullBackground = new ImageView(new Image(getClass().getResource("/background.jpg").toExternalForm()));
        fullBackground.setPreserveRatio(false);

        StackPane root = new StackPane();
        fullBackground.fitWidthProperty().bind(root.widthProperty());
        fullBackground.fitHeightProperty().bind(root.heightProperty());

        root.getChildren().addAll(fullBackground, content);


        Scene scene = new Scene(root, cell_size * 10 + 100, cell_size * 10 + 150);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Snakes and Ladders");
        primaryStage.show();

        updateTokens();

        File file = new File(save_game);
        if (file.exists()) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Load Saved Game");
            alert.setHeaderText("A saved game was found.");
            alert.setContentText("Do you want to load it?");

            ButtonType yes = new ButtonType("Yes");
            ButtonType no = new ButtonType("No");
            alert.getButtonTypes().setAll(yes, no);

            alert.showAndWait().ifPresent(type -> {
                if (type == yes) {
                    loadGame();
                }
            });
        }

    }

    private double[] getCellCenter(int position) {
        int row = (position - 1) / 10;
        int col = (row % 2 == 0)
                ? (position - 1) % 10
                : 9 - ((position - 1) % 10);
        double x = col * cell_size + cell_size / 2.0;
        double y = (9 - row) * cell_size + cell_size / 2.0;
        return new double[]{x, y};
    }

    private void onRollDice() {
        if (game.GameOver()) {
            status.setText("Game over! Please restart.");
            dice.setDisable(true);
            return;
        }

        dice.setDisable(true);

        String msgHuman = game.playTurn();
        status.setText(msgHuman);
        updateTokens();

        if (game.GameOver()) {
            dice.setDisable(true);
            return;
        }

        new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ignored) {}

            Platform.runLater(() -> {
                String msgComputer = game.playTurn();
                String combinedMsg = status.getText() + "\n" + msgComputer;
                status.setText(combinedMsg);
                updateTokens();

                dice.setDisable(game.GameOver());
            });
        }).start();
    }


    private void updateTokens() {
        int humanPosition = game.getPlayer1().getPosition();
        int computerPosition = game.getPlayer2().getPosition();
        boolean sameCell = humanPosition == computerPosition;

        moveToken(humanToken, humanPosition, true, sameCell);
        moveToken(computerToken, computerPosition, false, sameCell);
    }

    private void moveToken(Circle token, int position, boolean isHuman, boolean overlap) {
        if (position == 0) {
            token.setVisible(false);
            return;
        }
        token.setVisible(true);

        double[] center = getCellCenter(position);
        double offset = overlap ? (isHuman ? -8 : 8) : (isHuman ? -10 : 10);

        double targetX = center[0] + offset;
        double targetY = center[1] + offset;

        TranslateTransition transition = new TranslateTransition(Duration.millis(500), token);
        transition.setToX(targetX - token.getCenterX());
        transition.setToY(targetY - token.getCenterY());
        transition.setOnFinished(e -> {
            token.setCenterX(targetX);
            token.setCenterY(targetY);
            token.setTranslateX(0);
            token.setTranslateY(0);
        });
        transition.play();
    }

    private void resetGame() {
        Player human = new HumanPlayer("Human");
        Player computer = new ComputerPlayer();
        game = new Game(human, computer);
        status.setText("Game restarted! Human goes first.");
        dice.setDisable(false);
        updateTokens();
        new File(save_game).delete();

    }

    private void saveGame() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(save_game))) {
            GameState state = new GameState(
                    game.getPlayer1().getPosition(),
                    game.getPlayer2().getPosition(),
                    game.getCurrentPlayer() == game.getPlayer1()
            );
            out.writeObject(state);
            status.setText("Game saved!");
        } catch (IOException e) {
            e.printStackTrace();
            status.setText("Failed to save game.");
        }
    }

    private void loadGame() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(save_game))) {
            GameState state = (GameState) in.readObject();

            Player human = new HumanPlayer("Human");
            Player computer = new ComputerPlayer();
            game = new Game(human, computer);

            human.setPosition(state.getPlayer1Position());
            computer.setPosition(state.getPlayer2Position());

            game.setCurrentPlayer(state.Player1Turn() ? human : computer);

            updateTokens();
            status.setText("Game loaded from save.");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            status.setText("Failed to load saved game.");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}

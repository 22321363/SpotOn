import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.application.Platform;

public class Main extends Application {

    private Pane root;
    private Label scoreLabel;
    private Label livesLabel;
    private Label levelLabel;

    private int score = 0;
    private int lives = 3;
    private int level = 1;
    private int hits = 0;
    private boolean gameEnded = false;

    private Timeline spotGenerator;
    private AudioController audio;

    private final int WIDTH = 800;
    private final int HEIGHT = 600;

    @Override
    public void start(Stage stage) {
        root = new Pane();
        audio = new AudioController();

        scoreLabel = new Label("Score: 0");
        livesLabel = new Label("Lives: 3");
        levelLabel = new Label("Level: 1");

        scoreLabel.setLayoutX(20);
        scoreLabel.setLayoutY(20);

        livesLabel.setLayoutX(140);
        livesLabel.setLayoutY(20);

        levelLabel.setLayoutX(250);
        levelLabel.setLayoutY(20);

        root.getChildren().addAll(scoreLabel, livesLabel, levelLabel);

        root.setOnMouseClicked(e -> {
            if (!(e.getTarget() instanceof Spot)) {
                wrongClick();
            }
        });

        spotGenerator = new Timeline(
                new KeyFrame(Duration.seconds(0.5), e -> createSpot())
        );
        spotGenerator.setCycleCount(Timeline.INDEFINITE);
        spotGenerator.play();

        Scene scene = new Scene(root, WIDTH, HEIGHT);
        stage.setTitle("SpotOn Game");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    private void createSpot() {
        Spot spot = new Spot(WIDTH, HEIGHT, level);

        spot.setOnMouseClicked(e -> {
      	
            if (!spot.isClicked()) {
                spot.setClicked(true);
                root.getChildren().remove(spot);

                score += 10 * level;
                hits++;

                audio.playHit();
                updateLabels();

                if (hits % 10 == 0) {
                    levelUp();
                }
            }
        });

        spot.setOnFinished(() -> {

            if (gameEnded) {
                return;
            }

            if (!spot.isClicked()) {

                root.getChildren().remove(spot);

                lives--;

                audio.playDisappear();

                updateLabels();

                if (lives == 0) {
                    gameOver();
                }
            }
        });

        root.getChildren().add(spot);
        spot.startAnimation();
    }

    private void wrongClick() {
        score -= 15 * level;
        audio.playMiss();
        updateLabels();
    }

    private void levelUp() {
        level++;

        if (lives < 7) {
            lives++;
        }

        updateLabels();
    }

    private void updateLabels() {
        scoreLabel.setText("Score: " + score);
        livesLabel.setText("Lives: " + lives);
        levelLabel.setText("Level: " + level);
    }

    private void gameOver() {

        if (gameEnded) {
            return;
        }
        
        gameEnded = true;

        spotGenerator.stop();
        root.getChildren().removeIf(node -> node instanceof Spot);

        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Game Over");
            alert.setHeaderText("Game Over!");
            alert.setContentText("Final Score: " + score);
            alert.showAndWait();
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}
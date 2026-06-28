import javafx.animation.ParallelTransition;
import javafx.animation.PathTransition;
import javafx.animation.ScaleTransition;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.image.Image;
import javafx.util.Duration;

import java.io.File;
import java.util.Random;

public class Spot extends Circle {

    private boolean clicked = false;
    private ParallelTransition animation;
    private Runnable onFinished;

    public Spot(int paneWidth, int paneHeight, int level) {
        super(25);
  
        Random random = new Random();

        double startX = 50 + random.nextInt(paneWidth - 100);
        double startY = 70 + random.nextInt(paneHeight - 120);

        double endX = 50 + random.nextInt(paneWidth - 100);
        double endY = 70 + random.nextInt(paneHeight - 120);

        setCenterX(startX);
        setCenterY(startY);

        try {

            Random randomSpot = new Random();

            String imagePath;

            if (randomSpot.nextBoolean()) {
                imagePath = "assets/red_spot.png";
            } else {
                imagePath = "assets/green_spot.png";
            }

            Image image =
                    new Image(new File(imagePath).toURI().toString());

            setFill(new ImagePattern(image));

        } catch (Exception e) {

            System.out.println("IMAGE ERROR");
        }
        

        Line path = new Line(startX, startY, endX, endY);

        PathTransition move = new PathTransition();
        move.setDuration(Duration.seconds(Math.max(1.0, 4.0 - level * 0.3)));
        move.setPath(path);
        move.setNode(this);

        ScaleTransition shrink = new ScaleTransition();
        shrink.setDuration(Duration.seconds(Math.max(1.0, 4.0 - level * 0.3)));
        shrink.setNode(this);
        shrink.setToX(0.25);
        shrink.setToY(0.25);

        animation = new ParallelTransition(move, shrink);

        animation.setOnFinished(e -> {
            if (onFinished != null) {
                onFinished.run();
            }
        });
    }

    public void startAnimation() {
        animation.play();
    }

    public boolean isClicked() {
        return clicked;
    }

    public void setClicked(boolean clicked) {
        this.clicked = clicked;
    }

    public void setOnFinished(Runnable onFinished) {
        this.onFinished = onFinished;
    }
}
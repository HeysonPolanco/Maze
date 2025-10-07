package hellofx;

import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.scene.control.Label;
import javafx.util.Duration;

public class GameTimer {
    private Timeline timeline;
    private Label timerLabel;
    private int seconds = 0;
    private int totalSeconds = 0;
    public GameTimer() {
        timerLabel = new Label("Time: 00:00");
        
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            seconds++;
            totalSeconds++;
            updateTimerDisplay();
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
    }
    public void start() {
        timeline.play();
    }
    public void stop() {
        timeline.stop();
    }
    public void reset() {
        timeline.stop();
        seconds = 0;
        totalSeconds = 0;
        updateTimerDisplay();
    }
    private void updateTimerDisplay() {
        int minutes = seconds / 60;
        int secs = seconds % 60;
        timerLabel.setText(String.format("Time: %02d:%02d", minutes, secs));
    }
    public Label getTimerLabel() {
        return timerLabel;
    }
    public String getTotalTimeString() {
        int minutes = totalSeconds / 60;
        int secs = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, secs);
    }
    public int getTotalSeconds() {
        return totalSeconds;
    }
}

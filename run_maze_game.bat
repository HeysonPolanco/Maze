@echo off
echo Starting Maze Adventure Game...
java --module-path "javafx-sdk-21.0.1/lib" --add-modules javafx.controls,javafx.fxml --enable-native-access=javafx.graphics -cp bin hellofx.MazeGame
pause

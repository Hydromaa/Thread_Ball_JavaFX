package com.mycompany.thread_ball_fx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        new MainStage(stage);
    }

    public static void main(String[] args) {
        launch();
    }
}

package com.mycompany.thread_ball_fx;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainStage {

    public MainStage(Stage stage) {
        
        //Panneau principal
        MainPane mainPane = new MainPane();

        //Scene du panneau
        Scene scene = new Scene(mainPane, 1300, 900);

        //Paramètres
        stage.setTitle("Thread - Balles - JavaFX");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}

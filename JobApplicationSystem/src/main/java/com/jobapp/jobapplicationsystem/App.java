package com.jobapp.jobapplicationsystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("primary.fxml")
        );
        Scene scene = new Scene(loader.load());
        stage.setTitle("Job Application System");
        stage.setScene(scene);
        stage.setMinWidth(950);
        stage.setMinHeight(750);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
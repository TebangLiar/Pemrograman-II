package com.example.modul07;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        URL fxmlUrl = Main.class.getResource("main-view.fxml");
        if (fxmlUrl == null) {
            fxmlUrl = Main.class.getResource("/praktikum7/main-view.fxml");
        }
        if (fxmlUrl == null) {
            throw new IllegalStateException("File main-view.fxml tidak ditemukan di classpath.");
        }

        FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
        Scene scene = new Scene(fxmlLoader.load(), 600, 500);

        stage.setTitle("PRAKTIKUM7");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
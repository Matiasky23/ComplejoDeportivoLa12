package com.example.complejodeportivola12.repository;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/complejodeportivola12/vista-principal.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Complejo Deportivo La 12 — Gestión de Reservas");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
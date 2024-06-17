package fr.uga.iut2.genevent;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/fr/uga/iut2/genevent/vue/rally.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1600, 900);
        scene.getStylesheets().add(getClass().getResource("/fr/uga/iut2/genevent/vue/styles.css").toExternalForm());
        stage.setTitle("MyRally");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }

    // TEST

    public static void main(String[] args) {
        launch();
    }
}
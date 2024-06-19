package fr.uga.iut2.genevent;

import fr.uga.iut2.genevent.util.languages.Fr;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {


        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/fr/uga/iut2/genevent/vue/myRally.fxml"));
        Scene scene = new Scene(fxmlLoader.load());

        scene.getStylesheets().add(getClass().getResource("/fr/uga/iut2/genevent/vue/styles.css").toExternalForm());
        stage.setTitle(Fr.NOM_APPLI.getText());
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
        
    }

    public static void main(String[] args) {
        launch();
    }
}
package TimeTrace;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/menu.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Time Trace");
        primaryStage.getIcons().add(new javafx.scene.image.Image(getClass().getResourceAsStream("/media/icon.png")));
        primaryStage.setResizable(false);
        primaryStage.show();


    }

    public static void main(String[] args) {

        launch(args);
    }
}

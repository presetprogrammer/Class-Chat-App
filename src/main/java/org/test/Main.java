package org.test;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class Main extends Application {
    private static Stage primaryStage;
    private static String currentUser = null;
    private static String key;
    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;
        primaryStage.setOnCloseRequest(event -> {
            try {
                User.clearKey(currentUser, key);
            }
            catch(IOException ignored){}
        });

        FXMLLoader loader = new FXMLLoader(Main.class.getResource("main-page.fxml"));
        stage.setTitle("Chat Application");
        primaryStage.setScene(new Scene(loader.load(), 800, 600));
    }

    /**
     * Switches the scene to the specified FXML file.
     * @param fxmlFile the FXML file to load
     * @throws IOException if the FXML file cannot be loaded
     */
    public static void switchScene(String fxmlFile) throws IOException{
        FXMLLoader loader = new FXMLLoader(Main.class.getResource(fxmlFile));
        Scene scene = new Scene(loader.load(), 800, 600);
        primaryStage.setScene(scene);
    }

    /**
     * Switches the scene to the specified FXML file and passes the username to the controller.
     * @param fxmlFile the FXML file to load
     * @param username the username to pass to the controller
     * @throws IOException if the FXML file cannot be loaded
     */
    public static void switchScene(String fxmlFile, String username) throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource(fxmlFile));
        Scene scene = new Scene(loader.load(), 800, 600);
        primaryStage.setScene(scene);
    }

    public static void main(String[] args) {
        launch();
    }

    public static void setCurrentUser(String user){
        currentUser = user;
    }

    public static void clearCurrentUser(){
        currentUser = null;
    }

    public static String getCurrentUser(){
        return currentUser;
    }

    public static void setCurrentKey(String keyIn){
        key = keyIn;
    }
}

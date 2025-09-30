package org.test;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import java.io.IOException;

public class MainController {
    @FXML private PasswordField password;
    @FXML private TextField username;
    @FXML private Label invalidLabel;
    @FXML private Label createLabel;

    @FXML
    protected void onLoginClick() throws IOException {
        Main.switchScene("login.fxml");
    }

    @FXML
    protected void onSignupClick() throws IOException {
        Main.switchScene("signup.fxml");
    }

    @FXML
    protected void handleLogin(ActionEvent actionEvent) throws IOException {
        String user = username.getText();
        String pass = password.getText();
        User.addKey(user, pass);

        if(!(user.isBlank()) && !(pass.isBlank())) {
            if(User.authenticate(user, pass)){
                Main.switchScene("main-page.fxml", user);
            }
            else invalidLabel.setText("Invalid Username/Password");
        }
        else invalidLabel.setText("Invalid Username/Password");
    }

    @FXML
    protected void handleSignUp(ActionEvent actionEvent) throws InterruptedException, IOException {
        String user = username.getText();
        String pass = password.getText();

        switch(User.createUser(user, pass)){
            case 0 -> {
                createLabel.setText("Successfully created account!");
                Thread.sleep(50);
                Main.switchScene("home-page.fxml", user);
            }
            case 1 -> createLabel.setText("An account with that username already exists!");
        }
    }
}
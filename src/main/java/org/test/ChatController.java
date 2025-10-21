package org.test;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ChatController {
    public final InetAddress address;
    public final int port = 41400;
    private Socket socket;
    private PrintWriter out;
    private BufferedReader reader;
    private Thread rThread;
    
    @FXML private Button send;
    @FXML private Button exit;
    @FXML private TextField text;
    @FXML private Label chatArea;

    //Constructor to set up connection to server
    public ChatController() throws java.net.UnknownHostException {
        this.address = InetAddress.getByName("35.209.0.91");
        try{
            socket = new Socket(address, port);
            out = new PrintWriter(socket.getOutputStream(), true);
            rThread = new Thread(() -> {
                try{
                    String message;
                    while((message = reader.readLine()) != null){
                        String chat = message;
                        Platform.runLater(() -> chatArea.setText(chatArea.getText() + "\n" + chat));
                    }
                } catch(Exception e){
                    e.printStackTrace();
                }
            });
            rThread.start();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    //Send message to server
    private void sendMessage(User user, String message){
        if(message.isEmpty()){
            return;
        }
        else if(message.equalsIgnoreCase("/logout")){
            try{
                socket.close();
                rThread.interrupt();
                Main.switchScene("main-page.fxml", user.getUsername());
            }
            catch(Exception e){
                e.printStackTrace();
            }
        }
        else if(message.contains("/join ")){
            chatArea.setText(chatArea.getText() + "\n\n\n");
        }

        try{
            out.println(user.getUsername() + ": " + message);
        }
        catch(Exception e){

        }
    }

    //Handle send button click
    @FXML
    protected void onSendButtonClick(User user) {
        String message = text.getText();
        if(message.isEmpty()){
            return;
        }
        chatArea.setText(chatArea.getText() + "\n" + user.getUsername() + ": " + message);
        sendMessage(user, message);
        text.clear();
    }
}

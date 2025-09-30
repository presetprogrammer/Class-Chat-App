module org.example.irc_client {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.ikonli.javafx;
    requires java.desktop;

    opens org.example.irc_client to javafx.fxml;
    exports org.example.irc_client;
}
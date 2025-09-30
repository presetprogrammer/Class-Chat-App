package org.test;

import java.io.*;
import java.net.*;

public class Chat {
    public final int port = 41400;
    public final String address = "35.209.0.91";

    public Chat(User user) throws IOException {
        Socket socket = new Socket(address, port);

    }
}

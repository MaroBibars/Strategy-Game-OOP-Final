/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

/**
 *
 * @author kenzyelsebaie
 */
// the client sends the player score to the server and reads the answer
public class GameClient {
    private Socket socket;
    private InputStream is;
    private BufferedReader fromServer;
    private PrintWriter toServer;

    public String SendScore(String name, int score) {
        try {
            socket = new Socket("127.0.0.1", GameServer.PORT_NUMBER);
            openStreams();
            toServer.println(name + "," + score);
            String messageFromServer = fromServer.readLine();
            closeStreams();
            socket.close();
            return "Server said: " + messageFromServer;
        } catch (IOException e) {
            return "Trouble contacting the server";
        }
    }

    private void openStreams() throws IOException {
        is = socket.getInputStream();
        fromServer = new BufferedReader(new InputStreamReader(is));
        toServer = new PrintWriter(socket.getOutputStream(), true);
    }

    private void closeStreams() throws IOException {
        fromServer.close();
        toServer.close();
        is.close();
    }
}

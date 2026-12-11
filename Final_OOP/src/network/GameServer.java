/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package network;

import files.Helper;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;

/**
 *
 * @author kenzyelsebaie
 */
// the leaderboard server, it runs in its own thread so the game does not freeze while it waits
// the client sends "name,score" and the server answers with the best score
public class GameServer implements Runnable {

    public static final int PORT_NUMBER = 2500;
    private ServerSocket serverSocket;
    private Socket socket;
    private BufferedReader fromClient;
    private PrintWriter pwToClient;
    private HashMap<String, Integer> BestScores; // key = player name, value = his best score
    private String Status;

    public GameServer() {
        BestScores = new HashMap<String, Integer>();
        try {
            serverSocket = new ServerSocket(PORT_NUMBER);
            Status = "Server is waiting on port " + PORT_NUMBER;
        } catch (IOException e) {
            Status = "Port " + PORT_NUMBER + " is used";
        }
    }

    @Override
    public void run() {
        if (serverSocket == null) {
            return;
        }
        while (true) {
            try {
                socket = serverSocket.accept(); // wait for a client
                openStreams();
                String line = fromClient.readLine();
                pwToClient.println(ReadScore(line));
                closeStreams();
                socket.close();
            } catch (IOException e) {
                Status = "Trouble with a connection";
            }
        }
    }

    private String ReadScore(String line) {
        if (line == null) {
            return "Nothing received";
        }
        String[] parts = Helper.Tokenizer(line, ',');
        String name = parts[0];
        int score;
        try {
            score = Integer.parseInt(parts[1]);
        } catch (NumberFormatException e) {
            return "Score must be a number";
        }
        // keep only the best score of every player
        if (!BestScores.containsKey(name) || score > BestScores.get(name)) {
            BestScores.put(name, score);
        }
        return "Hello " + name + ", your score " + score + " is saved. Your best score is " + BestScores.get(name);
    }

    private void openStreams() throws IOException {
        fromClient = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        pwToClient = new PrintWriter(socket.getOutputStream(), true);
    }

    private void closeStreams() throws IOException {
        fromClient.close();
        pwToClient.close();
    }

    public String getStatus() {
        return Status;
    }
}

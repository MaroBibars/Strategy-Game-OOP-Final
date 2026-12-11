/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gui;

import files.UserStore;
import network.GameServer;

/**
 *
 * @author All Group Members
 */
// the main of the final (the midterm main is still in MidtermOOP and still works)
public class Final_OOP {

    public static GameServer Server;

    public static void main(String[] args) {
        UserStore.LoadUsers();

        // network must be with threads, the server waits for clients in the background
        Server = new GameServer();
        Thread serverThread = new Thread(Server);
        serverThread.start();

        LoginForm login = new LoginForm();
        login.setDefaultCloseOperation(3);
        login.setVisible(true);
    }
}

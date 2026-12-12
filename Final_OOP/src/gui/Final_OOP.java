package gui;

import files.UserStore;
import network.GameServer;

/**
 *
 * @author All Group Members
 */
public class Final_OOP {

    public static GameServer Server;

    public static void main(String[] args) {
        UserStore.LoadUsers();

        Server = new GameServer();
        Thread serverThread = new Thread(Server);
        serverThread.start();

        LoginForm login = new LoginForm();
        login.setDefaultCloseOperation(3);
        login.setVisible(true);
    }
}

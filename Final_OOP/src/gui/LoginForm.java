/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import MidtermOOP.Admin;
import MidtermOOP.Person;
import MidtermOOP.Player;
import exceptions.EmptyFieldException;
import exceptions.WrongLoginException;
import files.UserStore;
import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 *
 * @author kenzyelsebaie
 */
public class LoginForm extends JFrame {
    public JTextField NameField;
    public JTextField PasswordField;
    public JComboBox CivBox;
    public JButton LoginButton;
    public JButton RegisterButton;
    public JButton AdminButton;
    public JLabel MessageLabel;

    public LoginForm() {
        setTitle("Strategy Game - Login");
        setSize(420, 380);
        Container cp = getContentPane();
        cp.setLayout(null);

        JLabel title = new JLabel("Strategy Game");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        JLabel nameLabel = new JLabel("Name:");
        JLabel passLabel = new JLabel("Password:");
        JLabel civLabel = new JLabel("Civilization:");
        NameField = new JTextField();
        PasswordField = new JTextField();
        CivBox = new JComboBox();
        CivBox.addItem("Egyptians");
        CivBox.addItem("Romans");
        CivBox.addItem("Vikings");
        LoginButton = new JButton("Login");
        RegisterButton = new JButton("Register");
        AdminButton = new JButton("Admin");
        MessageLabel = new JLabel("Welcome! login or register");
        MessageLabel.setForeground(Color.BLUE);

        cp.add(title);
        title.setBounds(110, 15, 250, 40);
        cp.add(nameLabel);
        nameLabel.setBounds(40, 80, 100, 30);
        cp.add(NameField);
        NameField.setBounds(140, 80, 200, 30);
        cp.add(passLabel);
        passLabel.setBounds(40, 120, 100, 30);
        cp.add(PasswordField);
        PasswordField.setBounds(140, 120, 200, 30);
        cp.add(civLabel);
        civLabel.setBounds(40, 160, 100, 30);
        cp.add(CivBox);
        CivBox.setBounds(140, 160, 200, 30);
        cp.add(LoginButton);
        LoginButton.setBounds(40, 215, 100, 35);
        cp.add(RegisterButton);
        RegisterButton.setBounds(150, 215, 100, 35);
        cp.add(AdminButton);
        AdminButton.setBounds(260, 215, 100, 35);
        cp.add(MessageLabel);
        MessageLabel.setBounds(40, 270, 340, 30);

        LoginButton.addActionListener(new LoginHandler());
        RegisterButton.addActionListener(new LoginHandler());
        AdminButton.addActionListener(new AdminHandler());
    }

    private class LoginHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            String name = NameField.getText();
            String password = PasswordField.getText();
            try {
                if (e.getSource().equals(RegisterButton)) {
                    if (UserStore.Register(name, password)) {
                        MessageLabel.setText("Registered! now press login");
                    } else {
                        MessageLabel.setText(name + " already exists");
                    }
                }
                if (e.getSource().equals(LoginButton)) {
                    UserStore.Login(name, password);
                    Player player = new Player(name, name + "@game.com", password);
                    player.Login(name + "@game.com", password);
                    GameForm game = new GameForm(player, (String) CivBox.getSelectedItem());
                    game.setDefaultCloseOperation(3);
                    game.setVisible(true);
                    dispose();
                }
            } catch (EmptyFieldException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Empty", JOptionPane.ERROR_MESSAGE);
            } catch (WrongLoginException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Login failed", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private class AdminHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            Person admin = new Admin("Admin", "Admin@game.com", "admin", 1);
            if (admin.Login(NameField.getText() + "@game.com", PasswordField.getText())) {
                AdminForm adminForm = new AdminForm(admin);
                adminForm.setDefaultCloseOperation(3);
                adminForm.setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(null, "You are not the admin", "alert", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

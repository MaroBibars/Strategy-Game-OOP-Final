/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import MidtermOOP.Person;
import exceptions.EmptyFieldException;
import files.UserStore;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 *
 * @author kenzyelsebaie
 */
// the admin can insert, update, delete and search the users
public class AdminForm extends JFrame {
    public Person MyAdmin;
    public JTextField NameField;
    public JTextField PasswordField;
    public JButton InsertButton;
    public JButton UpdateButton;
    public JButton DeleteButton;
    public JButton SearchButton;
    public JButton LogoutButton;
    public JTextArea UsersArea;
    public JLabel MessageLabel;

    public AdminForm(Person admin) {
        MyAdmin = admin;
        setTitle("Strategy Game - Admin");
        setSize(520, 420);

        JPanel top = new JPanel(new GridLayout(2, 2));
        NameField = new JTextField();
        PasswordField = new JTextField();
        top.add(new JLabel("  User name:"));
        top.add(NameField);
        top.add(new JLabel("  Password:"));
        top.add(PasswordField);

        JPanel buttons = new JPanel(new GridLayout(5, 1));
        InsertButton = new JButton("Insert");
        UpdateButton = new JButton("Update");
        DeleteButton = new JButton("Delete");
        SearchButton = new JButton("Search");
        LogoutButton = new JButton("Logout");
        buttons.add(InsertButton);
        buttons.add(UpdateButton);
        buttons.add(DeleteButton);
        buttons.add(SearchButton);
        buttons.add(LogoutButton);

        UsersArea = new JTextArea(10, 30);
        UsersArea.setEditable(false);
        MessageLabel = new JLabel(" ");

        this.add(top, BorderLayout.NORTH);
        this.add(UsersArea, BorderLayout.CENTER);
        this.add(buttons, BorderLayout.EAST);
        this.add(MessageLabel, BorderLayout.SOUTH);

        AdminHandler handler = new AdminHandler();
        InsertButton.addActionListener(handler);
        UpdateButton.addActionListener(handler);
        DeleteButton.addActionListener(handler);
        SearchButton.addActionListener(handler);
        LogoutButton.addActionListener(handler);

        ShowUsers();
    }

    public void ShowUsers() {
        UsersArea.setText("All users (name , password)\n" + UserStore.AllUsers());
    }

    private class AdminHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            String name = NameField.getText();
            String password = PasswordField.getText();
            try {
                if (e.getSource().equals(InsertButton)) {
                    if (UserStore.Insert(name, password)) {
                        MessageLabel.setText(name + " inserted");
                    } else {
                        MessageLabel.setText(name + " already exists");
                    }
                }
                if (e.getSource().equals(UpdateButton)) {
                    if (UserStore.Update(name, password)) {
                        MessageLabel.setText(name + " updated");
                    } else {
                        MessageLabel.setText(name + " is not found");
                    }
                }
                if (e.getSource().equals(DeleteButton)) {
                    if (UserStore.Delete(name)) {
                        MessageLabel.setText(name + " deleted");
                    } else {
                        MessageLabel.setText(name + " is not found");
                    }
                }
                if (e.getSource().equals(SearchButton)) {
                    MessageLabel.setText(UserStore.Search(name));
                }
                if (e.getSource().equals(LogoutButton)) {
                    MyAdmin.Logout();
                    LoginForm login = new LoginForm();
                    login.setDefaultCloseOperation(3);
                    login.setVisible(true);
                    dispose();
                    return;
                }
            } catch (EmptyFieldException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Empty", JOptionPane.ERROR_MESSAGE);
            }
            ShowUsers();
        }
    }
}

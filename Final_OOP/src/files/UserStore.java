/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package files;

import exceptions.EmptyFieldException;
import exceptions.WrongLoginException;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Scanner;

/**
 *
 * @author kenzyelsebaie
 */
// keeps all the users in a hashmap (key = name, value = password)
// same file as the midterm: users.txt and every line is name,password
public class UserStore {

    public static final String FileName = "users.txt";
    public static HashMap<String, String> Users = new HashMap<String, String>();

    private UserStore() {
        // no objects, everything here is static
    }

    public static void LoadUsers() {
        Users.clear();
        try {
            Scanner sc = new Scanner(new File(FileName));
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = Helper.Tokenizer(line, ',');
                if (parts[1] != null) {
                    Users.put(parts[0], parts[1]);
                }
            }
            sc.close();
        } catch (Exception e) {
            // first time there is no file so we add the default user
            Users.put("Kenzy", "1234");
            SaveUsers();
        }
    }

    // rewrites the whole file (after update or delete)
    public static void SaveUsers() {
        try {
            PrintWriter pw = new PrintWriter(new File(FileName));
            for (String name : Users.keySet()) {
                pw.println(name + "," + Users.get(name));
            }
            pw.close();
        } catch (Exception e) {
        }
    }

    public static void CheckEmpty(String name, String password) throws EmptyFieldException {
        if (name.equals("") || password.equals("")) {
            throw new EmptyFieldException("Name and password can not be empty");
        }
    }

    public static boolean Login(String name, String password) throws EmptyFieldException, WrongLoginException {
        CheckEmpty(name, password);
        if (!Users.containsKey(name)) {
            throw new WrongLoginException("There is no user called " + name);
        }
        if (!Users.get(name).equals(password)) {
            throw new WrongLoginException("Wrong password");
        }
        return true;
    }

    // new user is appended at the end of the file
    public static boolean Register(String name, String password) throws EmptyFieldException {
        CheckEmpty(name, password);
        if (Users.containsKey(name)) {
            return false;
        }
        Users.put(name, password);
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FileName, true));
            bw.write(name + "," + password);
            bw.newLine();
            bw.close();
        } catch (Exception e) {
        }
        return true;
    }

    // admin functions
    public static boolean Insert(String name, String password) throws EmptyFieldException {
        return Register(name, password);
    }

    public static boolean Update(String name, String newPassword) throws EmptyFieldException {
        CheckEmpty(name, newPassword);
        if (!Users.containsKey(name)) {
            return false;
        }
        Users.put(name, newPassword);
        SaveUsers();
        return true;
    }

    public static boolean Delete(String name) {
        if (Users.remove(name) == null) {
            return false;
        }
        SaveUsers();
        return true;
    }

    public static String Search(String name) {
        if (Users.containsKey(name)) {
            return name + " is found, password: " + Users.get(name);
        }
        return name + " is not found";
    }

    public static String AllUsers() {
        String all = "";
        for (String name : Users.keySet()) {
            all = all + name + " , " + Users.get(name) + "\n";
        }
        return all;
    }
}

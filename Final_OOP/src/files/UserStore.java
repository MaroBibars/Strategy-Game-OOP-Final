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
public class UserStore {

    public static final String FileName = "users.txt";
    public static HashMap<String, String> Users = new HashMap<String, String>();

    private UserStore() {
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
            Users.put("Kenzy", "1234");
            SaveUsers();
        }
    }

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

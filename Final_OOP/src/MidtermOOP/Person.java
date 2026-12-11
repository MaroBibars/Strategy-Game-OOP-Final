/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author asus
 */
public abstract class Person {
    private String Name;
    private String Email;
    private String Password;
    private boolean LoggedIn;

    public Person(String name, String email, String password) {
        Name = name;
        Email = email;
        Password = password;
    }

    public boolean Login(String email, String password) {
        if (Email.equals(email) && Password.equals(password)) {
            LoggedIn = true;
            return true;
        }
        return false;
    }

    public void Logout() {
        LoggedIn = false;
    }

    public boolean isLoggedIn() {
        return LoggedIn;
    }

    // each user type returns its own menu text (classes do not print)
    public abstract String GetMenu();

    public String getName() { return Name; }
    public void setName(String name) { Name = name; }
    public String getEmail() { return Email; }
    public void setEmail(String email) { Email = email; }
    public String getPassword() { return Password; }
    public void setPassword(String password) { Password = password; }
}

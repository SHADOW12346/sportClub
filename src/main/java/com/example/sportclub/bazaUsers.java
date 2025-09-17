package com.example.sportclub;

public class bazaUsers {

    public bazaUsers(int ID, String login, String password, String name, String role) {
        this.ID = ID;
        Login = login;
        Password = password;
        Name = name;
        Role = role;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getLogin() {
        return Login;
    }

    public void setLogin(String login) {
        Login = login;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getRole() {
        return Role;
    }

    public void setRole(String role) {
        Role = role;
    }

    int ID;
    String Login,Password,Name,Role;



}

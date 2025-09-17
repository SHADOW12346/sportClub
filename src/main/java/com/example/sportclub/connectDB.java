package com.example.sportclub;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


import javax.swing.*;
import java.sql.*;
public class connectDB {

    public static Connection ConnectDb() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = (Connection) DriverManager.getConnection("jdbc:mysql://localhost/sportClub", "root", "");
            return conn;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
            return null;
        }
    }

    public static ObservableList<bazaUsers> getUsers() {
        Connection connTABL = ConnectDb();
        ObservableList<bazaUsers> list = FXCollections.observableArrayList();
        try {
            assert connTABL != null;
            PreparedStatement ps1 = connTABL.prepareStatement("select * from Users where role = 'User'");
            ResultSet rs1 = ps1.executeQuery();

            while (rs1.next()) {
                list.add(new bazaUsers(Integer.parseInt(rs1.getString("ID")), rs1.getString("Login"), rs1.getString("Password"), rs1.getString("Name"), rs1.getString("Role")));
            }
        } catch (Exception ignored) {
        }
        return list;
    }
}
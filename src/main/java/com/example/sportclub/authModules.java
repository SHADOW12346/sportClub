package com.example.sportclub;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.IOException;
import java.sql.*;


public class authModules {
    static ResultSet rs = null;
    static Connection conn = null;
    static PreparedStatement pst = null;

    public static boolean isExistUser(String login) throws SQLException { ///Проверка существования такого пользователя в БД
        conn = connectDB.ConnectDb();
        String sql = "Select * from Users where Login = ?";
        pst = conn.prepareStatement(sql);
        pst.setString(1, login);
        rs = pst.executeQuery();

        if (rs.next()) {
            return true;
        }

        return false;

    }

    public static void regOnTraining(String nameUser, String typeTraining, Date Date) throws SQLException {
        conn = connectDB.ConnectDb();
        String sql = "Insert into records (userName,typeTraining,Date) values (?,?,?)";

        pst = conn.prepareStatement(sql);

        pst.setString(1, nameUser);
        pst.setString(2, typeTraining);
        pst.setString(3, String.valueOf(Date));
        pst.execute();
    }

    public static void regUser(String login, String password, String name) throws SQLException { ///Регистрация пользователя(Внесения данных в БД)
        if (!isExistUser(login)) { ///Если пользователя нету в БД
            conn = connectDB.ConnectDb();
            String sql = "Insert into Users (Login,Password,Name,Role) values (?,?,?,'User')";

            pst = conn.prepareStatement(sql);

            pst.setString(1, login);
            pst.setString(2, password);
            pst.setString(3, name);
            pst.execute();
        } else {
            JOptionPane.showMessageDialog(null, "Данный пользователь уже зарегистрирован", "ERROR", JOptionPane.ERROR_MESSAGE);
            return;
        }
    }

    public static boolean isUser(String login, String password) throws SQLException { ///Проверка роли "User" у пользователя
        conn = connectDB.ConnectDb();
        String sql = "Select * from Users where Login = ? and Password = ? and Role = 'User'";
        pst = conn.prepareStatement(sql);

        pst.setString(1, login);
        pst.setString(2, password);
        rs = pst.executeQuery();

        if (rs.next()) {
            return true;
        }
        return false;
    }

    public static boolean isAdmin(String login, String password) throws SQLException { ///Проверка роли "Admin" у пользователя
        conn = connectDB.ConnectDb();
        String sql = "Select * from Users where Login = ? and Password = ? and Role = 'Admin'";
        pst = conn.prepareStatement(sql);

        pst.setString(1, login);
        pst.setString(2, password);
        rs = pst.executeQuery();

        if (rs.next()) {
            return true;
        }
        return false;

    }

    public static String getNameUser(int ID) throws SQLException { ///Получение логина с бд пользователя
        conn = connectDB.ConnectDb();
        String sql = "Select Name from Users where ID = ?";
        pst = conn.prepareStatement(sql);
        pst.setString(1, String.valueOf(ID));
        rs = pst.executeQuery();
        if (rs.next()){
            return rs.getString(1);
        }
        return "ERROR";
    }


    public static String getLoginUser(int ID) throws SQLException { ///Получение логина с бд пользователя
        conn = connectDB.ConnectDb();
        String sql = "Select Login from Users where ID = ?";
        pst = conn.prepareStatement(sql);
        pst.setString(1, String.valueOf(ID));
        rs = pst.executeQuery();
        if (rs.next()){
            return rs.getString("Login");
        }
        return "ERROR";
    }

    public static int getIDUser(String login) throws SQLException { ///Получение ID пользователя для дальнейшего облегчения работы с данными пользователя
        conn = connectDB.ConnectDb();
        String sql = "Select ID from Users where Login = ?";
        pst = conn.prepareStatement(sql);
        pst.setString(1, login);
        rs = pst.executeQuery();
        if (rs.next()){
            return rs.getInt(1);
        }
        return 666;
    }
}
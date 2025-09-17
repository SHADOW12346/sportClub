package com.example.sportclub;

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import javax.swing.*;

import static com.example.sportclub.connectDB.getUsers;
import static javax.swing.JOptionPane.showInputDialog;

public class usersController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TableColumn<bazaUsers, Integer> ID;

    @FXML
    private Button addBtn;

    @FXML
    private Button back;

    @FXML
    private Button changeBtn;

    @FXML
    private Button deleteBtn;

    @FXML
    private TableColumn<bazaUsers, String> log;

    @FXML
    private TableColumn<bazaUsers, String> name;

    @FXML
    private TableColumn<bazaUsers, String> password;

    @FXML
    private TableView<bazaUsers> table;

    ObservableList<bazaUsers> listBAPA2;
    ResultSet rs = null;
    Connection conn = null;
    PreparedStatement pst = null;

    @FXML
    void Add(ActionEvent event) throws SQLException {
        String log = authModules.getLoginUser(HelloController.ID);
        if(!authModules.isExistUser(log)){
            String userLog = JOptionPane.showInputDialog(null, "Логин");
            if (userLog.isEmpty()){
                JOptionPane.showMessageDialog(null,"Вы не ввели логин");
                return;
            }
            String userPassword = JOptionPane.showInputDialog(null, "Пароль");
            if (userPassword.isEmpty()){
                JOptionPane.showMessageDialog(null,"Вы не ввели Пароль");
                return;
            }
            String userName = JOptionPane.showInputDialog(null, "Имя");
            if (userPassword.isEmpty()){
                JOptionPane.showMessageDialog(null,"Вы не ввели Имя");
                return;
            }

            conn = connectDB.ConnectDb();
            String sql = "insert into Users (Login,Password,Name,Role) values (?,?,?,'User')";
            assert conn != null;
            pst = conn.prepareStatement(sql);
            pst.setString(1, userLog);
            pst.setString(2, userPassword);
            pst.setString(3, userName);

            pst.execute();
            }
        updateDate();
    }

    @FXML
    void change(ActionEvent event) {

    }

    @FXML
    void delete(ActionEvent event) throws SQLException {
        conn = connectDB.ConnectDb();
        int IDdel = Integer.parseInt(showInputDialog(null, "Введите ID игрока, которого нужно удалить", "Удаление по ID", JOptionPane.WARNING_MESSAGE));
        String sql3 = "Delete from Users where id = ?";
        assert conn != null;
        pst = conn.prepareStatement(sql3);
        pst.setString(1, String.valueOf(IDdel));
        pst.execute();
        updateDate();
    }

    @FXML
    void goBack(ActionEvent event) {

    }

    void updateDate(){
        ID.setCellValueFactory(new PropertyValueFactory<bazaUsers, Integer>("ID"));
        log.setCellValueFactory(new PropertyValueFactory<bazaUsers, String>("Login"));
        password.setCellValueFactory(new PropertyValueFactory<bazaUsers, String>("Password"));
        name.setCellValueFactory(new PropertyValueFactory<bazaUsers, String>("Name"));


        listBAPA2 = getUsers();
        table.setItems(listBAPA2);

    }

    @FXML
    void initialize() {
        updateDate();
        assert ID != null : "fx:id=\"ID\" was not injected: check your FXML file 'Users.fxml'.";
        assert addBtn != null : "fx:id=\"addBtn\" was not injected: check your FXML file 'Users.fxml'.";
        assert back != null : "fx:id=\"back\" was not injected: check your FXML file 'Users.fxml'.";
        assert changeBtn != null : "fx:id=\"changeBtn\" was not injected: check your FXML file 'Users.fxml'.";
        assert deleteBtn != null : "fx:id=\"deleteBtn\" was not injected: check your FXML file 'Users.fxml'.";
        assert log != null : "fx:id=\"log\" was not injected: check your FXML file 'Users.fxml'.";
        assert name != null : "fx:id=\"name\" was not injected: check your FXML file 'Users.fxml'.";
        assert password != null : "fx:id=\"password\" was not injected: check your FXML file 'Users.fxml'.";
        assert table != null : "fx:id=\"table\" was not injected: check your FXML file 'Users.fxml'.";

    }

}

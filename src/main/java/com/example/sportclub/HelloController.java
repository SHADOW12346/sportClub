package com.example.sportclub;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;


public class HelloController {

    public static int ID;

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button butJoin;

    @FXML
    private Button butReg;

    @FXML
    private TextField login;

    @FXML
    private TextField password;


    @FXML
    void Join(ActionEvent event) throws SQLException, IOException {
        String userLogin = login.getText().toString();
        String userPassword = password.getText().toString();

        if (login.getText().trim().isEmpty() || password.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Не все поля заполнены", "Предупреждение", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (authModules.isUser(userLogin,userPassword)){
            ID = authModules.getIDUser(userLogin);

            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
            Stage stage = (Stage) butJoin.getScene().getWindow();
            stage.close();

            FXMLLoader fxmlLoader1 = new FXMLLoader(HelloApplication.class.getResource("userMenu.fxml"));
            Scene scene = new Scene(fxmlLoader1.load(), 600, 400);
            Stage stage1 = new Stage();
            stage.setTitle("Меню пользователя");
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();


        }
        else if (authModules.isAdmin(userLogin,userPassword)){ ///Если пользователь зашел под ролью "Admin"
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
            Stage stage = (Stage) butJoin.getScene().getWindow();
            stage.close();

            FXMLLoader fxmlLoader1 = new FXMLLoader(HelloApplication.class.getResource("adminMenu.fxml"));
            Scene scene = new Scene(fxmlLoader1.load(), 524, 346);
            Stage stage1 = new Stage();
            stage.setTitle("Меню админа");
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        }
        else{
            JOptionPane.showMessageDialog(null, "Неправильный логин или пароль", "Ошибка авторизации", JOptionPane.ERROR_MESSAGE);
            return;
        }
    }

    @FXML
    void Registration(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Stage stage = (Stage) butJoin.getScene().getWindow();
        stage.close();

        FXMLLoader fxmlLoader1 = new FXMLLoader(HelloApplication.class.getResource("regMenu.fxml"));
        Scene scene = new Scene(fxmlLoader1.load(), 600, 400);
        Stage stage1 = new Stage();
        stage.setTitle("Регистрация");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();

    }

    @FXML
    void initialize() throws SQLException {
        assert butJoin != null : "fx:id=\"butJoin\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert butReg != null : "fx:id=\"butReg\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert login != null : "fx:id=\"login\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert password != null : "fx:id=\"password\" was not injected: check your FXML file 'hello-view.fxml'.";

    }

}

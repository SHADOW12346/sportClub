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

public class regMenuController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button btnBack;

    @FXML
    private Button btnReg;

    @FXML
    private TextField userLogin;

    @FXML
    private TextField userName;

    @FXML
    private TextField userPassword;

    @FXML
    void Registation(ActionEvent event) throws SQLException, IOException {
        if (userLogin.getText().trim().isEmpty() & userName.getText().trim().isEmpty() & userPassword.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(null, "Не все поля заполнены", "Ошибка полей", JOptionPane.ERROR_MESSAGE);
            return;
        }
        else {
            authModules.regUser(userLogin.getText(),userPassword.getText(),userName.getText());

            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("regMenu.fxml"));
            Stage stage = (Stage) btnBack.getScene().getWindow();
            stage.close();

            FXMLLoader fxmlLoader1 = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
            Scene scene = new Scene(fxmlLoader1.load(), 400, 400);
            Stage stage1 = new Stage();
            stage.setTitle("Меню авторизации");
            stage.setScene(scene);
            stage.show();
        }

    }

    @FXML
    void back(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("regMenu.fxml"));
        Stage stage = (Stage) btnBack.getScene().getWindow();
        stage.close();

        FXMLLoader fxmlLoader1 = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader1.load(), 600, 400);
        Stage stage1 = new Stage();
        stage.setResizable(false);
        stage.setTitle("Меню авторизации");
        stage.setScene(scene);
        stage.show();

    }

    @FXML
    void initialize() {
        assert btnBack != null : "fx:id=\"btnBack\" was not injected: check your FXML file 'regMenu.fxml'.";
        assert btnReg != null : "fx:id=\"btnReg\" was not injected: check your FXML file 'regMenu.fxml'.";
        assert userLogin != null : "fx:id=\"userLogin\" was not injected: check your FXML file 'regMenu.fxml'.";
        assert userName != null : "fx:id=\"userName\" was not injected: check your FXML file 'regMenu.fxml'.";
        assert userPassword != null : "fx:id=\"userPassword\" was not injected: check your FXML file 'regMenu.fxml'.";

    }

}

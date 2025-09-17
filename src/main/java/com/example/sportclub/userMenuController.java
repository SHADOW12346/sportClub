package com.example.sportclub;

import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import static com.example.sportclub.HelloController.ID;


import javax.swing.*;

public class userMenuController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ImageView butExit;

    @FXML
    private Button butTakeFirstLesson;

    @FXML
    private Button butTakeSecondLesson;

    @FXML
    private DatePicker date;

    @FXML
    private DatePicker date2;

    @FXML
    private Label nameUser;


    @FXML
    void Exit(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("userMenu.fxml"));
        Stage stage = (Stage) butExit.getScene().getWindow();
        stage.close();

        FXMLLoader fxmlLoader1 = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader1.load(), 400, 400);
        Stage stage1 = new Stage();
        stage.setTitle("Меню авторизации");
        stage.setScene(scene);
        stage.show();

    }

    @FXML
    void takeFirstLesson(ActionEvent event) throws SQLException {
        if (date.getValue() == null){
            JOptionPane.showMessageDialog(null, "Не выбрана дата", "Ошибка даты", JOptionPane.ERROR_MESSAGE);
            return;
        }
        else{
            String login = authModules.getLoginUser(ID);
            authModules.regOnTraining(login,"Solo", Date.valueOf(date.getValue()));
            date.setValue(null);
        }

    }

    @FXML
    void takeSecondLesson(ActionEvent event) throws SQLException {
        if (date2.getValue() == null){
            JOptionPane.showMessageDialog(null, "Не выбрана дата", "Ошибка даты", JOptionPane.ERROR_MESSAGE);
            return;
        }
        else{
            String login = authModules.getLoginUser(ID);
            authModules.regOnTraining(login,"With Coach", Date.valueOf(date.getValue()));
            date2.setValue(null);
        }

    }

    void showNameUser() throws SQLException {
        String name = authModules.getNameUser(ID);
        nameUser.setText(name);
    }

    @FXML
    void initialize() throws SQLException {
        showNameUser();
        assert butExit != null : "fx:id=\"butExit\" was not injected: check your FXML file 'userMenu.fxml'.";
        assert butTakeFirstLesson != null : "fx:id=\"butTakeFirstLesson\" was not injected: check your FXML file 'userMenu.fxml'.";
        assert butTakeSecondLesson != null : "fx:id=\"butTakeSecondLesson\" was not injected: check your FXML file 'userMenu.fxml'.";
        assert date != null : "fx:id=\"date\" was not injected: check your FXML file 'userMenu.fxml'.";
        assert date2 != null : "fx:id=\"date2\" was not injected: check your FXML file 'userMenu.fxml'.";
        assert nameUser != null : "fx:id=\"nameUser\" was not injected: check your FXML file 'userMenu.fxml'.";

    }

}

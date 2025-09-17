package com.example.sportclub;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class adminMenuController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button back;

    @FXML
    private Button btnUsers;

    @FXML
    private Button lessons;

    @FXML
    void goBack(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("adminMenu.fxml"));
        Stage stage = (Stage) btnUsers.getScene().getWindow();
        stage.close();

        FXMLLoader fxmlLoader1 = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader1.load(), 380, 300);
        Stage stage1 = new Stage();
        stage.setTitle("Авторизация");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();

    }

    @FXML
    void goLessons(ActionEvent event) {


    }

    @FXML
    void goUsers(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("adminMenu.fxml"));
        Stage stage = (Stage) btnUsers.getScene().getWindow();
        stage.close();

        FXMLLoader fxmlLoader1 = new FXMLLoader(HelloApplication.class.getResource("Users.fxml"));
        Scene scene = new Scene(fxmlLoader1.load(), 600, 400);
        Stage stage1 = new Stage();
        stage.setTitle("Пользователи");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();

    }

    @FXML
    void initialize() {
        assert back != null : "fx:id=\"back\" was not injected: check your FXML file 'adminMenu.fxml'.";
        assert btnUsers != null : "fx:id=\"btnUsers\" was not injected: check your FXML file 'adminMenu.fxml'.";
        assert lessons != null : "fx:id=\"lessons\" was not injected: check your FXML file 'adminMenu.fxml'.";

    }

}

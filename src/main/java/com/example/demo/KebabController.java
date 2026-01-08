package com.example.demo;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class KebabController {
    @FXML
    private TextField nameField, nickField, phoneField;
    @FXML
    private Button addCon, delete, update;
    @FXML
    private ListView<Kebab> kebabListView;

    @FXML
    protected void initialize() {
        kebabListView.getItems().add(new Kebab("michal", "misko", "607 071 234"));
    }

    @FXML
    public void pridejKebab() {
        Kebab kebab = kebabListView.getSelectionModel().getSelectedItem();

        if (!nameField.getText().isEmpty() && !nickField.getText().isEmpty() && !phoneField.getText().isEmpty()) {
            try {
                kebabListView.getItems().add(new Kebab(nameField.getText(), nickField.getText(), phoneField.getText()));
                nameField.clear();
                nickField.clear();
                phoneField.clear();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning");
            alert.setHeaderText("Dulezite upozorneni");
            alert.setContentText("Pro pridani kontaktu je nutne vyplnit policka");
            alert.showAndWait();
        }


    }

    @FXML
    public void vyberUcitele() throws IllegalAccessException {
        Kebab vybrany = kebabListView.getSelectionModel().getSelectedItem();
        if (vybrany != null) {

        }
        else {
            kebabListView.getItems().remove(kebabListView.getSelectionModel().getSelectedItem());
        }

    }
}
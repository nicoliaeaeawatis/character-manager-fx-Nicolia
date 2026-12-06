package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

/** Controller untuk CharacterView.fxml: mengatur alur View dan Model, tanpa aturan bisnis. */
public class CharacterController {

    @FXML private Label countLabel;
    @FXML private TextField nameField;
    @FXML private ComboBox<CharacterType> typeCombo;
    @FXML private Spinner<Integer> levelSpinner;
    @FXML private Label messageLabel;
    @FXML private VBox cardsBox;
    @FXML private Label statusLabel;

    private CharacterManager manager;

    @FXML
    private void initialize() {
        typeCombo.getItems().setAll(CharacterType.values());
        typeCombo.getSelectionModel().selectFirst();
        levelSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1));
        clearMessage();
    }

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    @FXML
    private void handleSave() {
        clearMessage();

        String name = nameField.getText().trim();
        String problem = validateName(name);
        if (problem != null) {
            showError(problem, nameField);
            return;
        }

        int level;
        try {
            level = Integer.parseInt(levelSpinner.getEditor().getText().trim());
        } catch (NumberFormatException ex) {
            showError("Level harus berupa angka antara 1 sampai 99.", levelSpinner);
            return;
        }

        CharacterType role = typeCombo.getValue();

        try {
            manager.addCharacter(new Character(name, role, level, 100, 10));
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage(), nameField);
            return;
        }

        nameField.clear();
        typeCombo.getSelectionModel().selectFirst();
        levelSpinner.getValueFactory().setValue(1);
        showSuccess("Karakter berhasil ditambahkan!");
        nameField.requestFocus();
        refreshList();
    }

    private String validateName(String name) {
        if (name.isEmpty())                  return "Nama karakter wajib diisi.";
        if (name.length() > 20)              return "Nama maksimal 20 karakter.";
        if (!name.matches("[A-Za-z0-9 ]+"))  return "Nama hanya boleh berisi huruf, angka, dan spasi.";
        if (manager.isNameTaken(name))       return "Nama karakter sudah digunakan.";
        if (name.contains("  "))             return "Nama tidak boleh memiliki dua spasi berurutan.";
        return null;
    }

    private void refreshList() {
        cardsBox.getChildren().clear();
        for (Character c : manager.getAllCharacters()) {
            cardsBox.getChildren().add(createCard(c));
        }
        int total = manager.getTotalCharacters();
        countLabel.setText(total + " karakter");
        statusLabel.setText("Total: " + total + " karakter  |  Siap");
    }

    private Label createCard(Character c) {
        String info = c.getName() + " | " + c.getType()
                    + " | Lv." + c.getLevel()
                    + " | HP:" + c.getHitPoints()
                    + " | ATK:" + c.getAttack();
        Label card = new Label(info);
        card.setMaxWidth(Double.MAX_VALUE);
        card.setStyle("-fx-background-color: #dfe6e9; -fx-background-radius: 6; -fx-padding: 8 12;");
        return card;
    }

    private void showError(String text, Control source) {
        messageLabel.setText(text);
        messageLabel.setStyle("-fx-text-fill: #d63031;");
        source.setStyle("-fx-border-color: #d63031; -fx-border-width: 2;");
        source.requestFocus();
    }

    private void showSuccess(String text) {
        messageLabel.setText(text);
        messageLabel.setStyle("-fx-text-fill: #0a8f6a;");
    }

    private void clearMessage() {
        messageLabel.setText(" ");
        messageLabel.setStyle("");
        nameField.setStyle("");
        levelSpinner.setStyle("");
    }
}
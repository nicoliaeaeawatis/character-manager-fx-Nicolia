
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;

public class CharacterController {

    @FXML private Label countLabel;
    @FXML private Label nameCounter;
    @FXML private Label messageLabel;
    @FXML private Label statusLabel;

    @FXML private TextField nameField;
    @FXML private ComboBox<CharacterType> typeCombo;
    @FXML private ComboBox<String> filterCombo;
    @FXML private Spinner<Integer> levelSpinner;

    @FXML private VBox cardsBox;

    @FXML private Button saveButton;
    @FXML private Button deleteButton;

    private CharacterManager manager;
    private Character selectedCharacter;

    @FXML
    private void initialize() {

        // Mengisi pilihan role
        typeCombo.getItems().setAll(CharacterType.values());
        typeCombo.getSelectionModel().selectFirst();

        // Mengisi pilihan filter
        filterCombo.getItems().add("Semua");

        for (CharacterType type : CharacterType.values()) {
            filterCombo.getItems().add(type.name());
        }

        filterCombo.getSelectionModel().selectFirst();

        // Mengatur spinner level
        levelSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1)
        );

        // Listener untuk perubahan nama
        nameField.textProperty().addListener(
                (observable, oldValue, newValue) -> {

                    updateNameCounter();

                    saveButton.setDisable(
                            newValue == null || newValue.trim().isEmpty()
                    );

                    clearMessage();
                }
        );

        updateNameCounter();
        saveButton.setDisable(true);
        deleteButton.setDisable(true);

        clearMessage();
    }

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    // =========================
    // EVENT SIMPAN
    // =========================

    @FXML
    private void handleSave() {

        clearMessage();

        if (manager == null) {
            showError("Model belum tersedia.", nameField);
            return;
        }

        String name = nameField.getText().trim();

        String problem = validateName(name);

        if (problem != null) {
            showError(problem, nameField);
            return;
        }

        int level;

        try {
            level = Integer.parseInt(
                    levelSpinner.getEditor().getText().trim()
            );
        } catch (NumberFormatException ex) {
            showError(
                    "Level harus berupa angka antara 1 sampai 99.",
                    levelSpinner
            );
            return;
        }

        if (level < 1 || level > 99) {
            showError(
                    "Level harus antara 1 sampai 99.",
                    levelSpinner
            );
            return;
        }

        CharacterType role = typeCombo.getValue();

        if (role == null) {
            showError("Silakan pilih role karakter.", typeCombo);
            return;
        }

        try {
            manager.addCharacter(
                    new Character(name, role, level, 100, 10)
            );

            resetForm();

            refreshList();

            showSuccess("Karakter berhasil ditambahkan!");

            nameField.requestFocus();

        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage(), nameField);
        }
    }

    // =========================
    // VALIDASI NAMA
    // =========================

    private String validateName(String name) {

        if (name.isEmpty()) {
            return "Nama karakter wajib diisi.";
        }

        if (name.length() > 20) {
            return "Nama maksimal 20 karakter.";
        }

        if (!name.matches("[A-Za-z0-9 ]+")) {
            return "Nama hanya boleh berisi huruf, angka, dan spasi.";
        }

        if (name.contains("  ")) {
            return "Nama tidak boleh memiliki dua spasi berurutan.";
        }

        if (manager.isNameTaken(name)) {
            return "Nama karakter sudah digunakan.";
        }

        return null;
    }

    // =========================
    // CHANGE LISTENER COUNTER
    // =========================

    private void updateNameCounter() {

        String name = nameField.getText();

        if (name == null) {
            name = "";
        }

        nameCounter.setText(name.length() + "/20");
    }

    // =========================
    // EVENT KEYBOARD ESC
    // =========================

    @FXML
    private void handleNameKey(KeyEvent event) {

        if (event.getCode() == KeyCode.ESCAPE) {

            resetForm();

            statusLabel.setText("Form berhasil dikosongkan.");

            nameField.requestFocus();

            event.consume();
        }
    }

    // =========================
    // RESET FORM
    // =========================

    private void resetForm() {

        nameField.clear();

        typeCombo.getSelectionModel().selectFirst();

        levelSpinner.getValueFactory().setValue(1);

        clearMessage();
    }

    // =========================
    // FILTER ROLE
    // =========================

    @FXML
    private void handleFilter() {

        if (manager == null || filterCombo == null) {
            return;
        }

        if (filterCombo.getValue() == null) {
            return;
        }

        selectedCharacter = null;

        updateDeleteButton();

        refreshList();
    }

    // =========================
    // REFRESH DAFTAR KARAKTER
    // =========================

    private void refreshList() {

        if (manager == null || cardsBox == null) {
            return;
        }

        cardsBox.getChildren().clear();

        List<Character> visibleCharacters;

        String selectedFilter = filterCombo.getValue();

        if (selectedFilter == null || selectedFilter.equals("Semua")) {

            visibleCharacters = manager.getAllCharacters();

        } else {

            try {
                CharacterType type =
                        CharacterType.valueOf(selectedFilter);

                visibleCharacters = manager.findByType(type);

            } catch (IllegalArgumentException ex) {
                visibleCharacters = new ArrayList<>();
            }
        }

        for (Character character : visibleCharacters) {
            cardsBox.getChildren().add(createCard(character));
        }

        int total = manager.getTotalCharacters();

        countLabel.setText(
                visibleCharacters.size() + " dari " + total
        );

        statusLabel.setText(
                "Menampilkan " + visibleCharacters.size()
                + " dari " + total + " karakter."
        );

        updateDeleteButton();
    }

    // =========================
    // MEMBUAT KARTU KARAKTER
    // =========================

    private Label createCard(Character character) {

        String info = character.getName()
                + " | " + character.getType()
                + " | Lv." + character.getLevel()
                + " | HP:" + character.getHitPoints()
                + " | ATK:" + character.getAttack();

        Label card = new Label(info);

        card.setMaxWidth(Double.MAX_VALUE);

        applyCardStyle(card, false);

        // EVENT MOUSE ENTERED
        card.setOnMouseEntered(event -> {

            if (selectedCharacter != character) {
                applyCardStyle(card, true);
            }
        });

        // EVENT MOUSE EXITED
        card.setOnMouseExited(event -> {

            applyCardStyle(
                    card,
                    false
            );
        });

        // EVENT MOUSE CLICKED
        card.setOnMouseClicked(event -> {

            if (event.getClickCount() == 2) {

                // Klik ganda: salin nama ke form
                nameField.setText(character.getName());

                nameField.requestFocus();

                nameField.positionCaret(
                        nameField.getText().length()
                );

                statusLabel.setText(
                        "Nama " + character.getName()
                        + " disalin ke form."
                );

            } else {

                // Klik tunggal: pilih atau batalkan pilihan
                if (selectedCharacter == character) {

                    selectedCharacter = null;

                    statusLabel.setText(
                            "Pilihan karakter dibatalkan."
                    );

                } else {

                    selectedCharacter = character;

                    statusLabel.setText(
                            "Terpilih: " + character.getName()
                            + " | " + character.getType()
                            + " | Level " + character.getLevel()
                    );
                }

                updateCardSelection();
                updateDeleteButton();
            }
        });

        return card;
    }

    // =========================
    // STYLE KARTU
    // =========================

    private void applyCardStyle(Label card, boolean hover) {

        boolean selected =
                card.getText().startsWith(
                        selectedCharacter == null
                                ? "\u0000"
                                : selectedCharacter.getName() + " |"
                );

        if (selected) {

            card.setStyle(
                    "-fx-background-color: #74b9ff;"
                    + "-fx-background-radius: 6;"
                    + "-fx-padding: 12;"
                    + "-fx-font-weight: bold;"
            );

        } else if (hover) {

            card.setStyle(
                    "-fx-background-color: #b2bec3;"
                    + "-fx-background-radius: 6;"
                    + "-fx-padding: 12;"
            );

        } else {

            card.setStyle(
                    "-fx-background-color: #dfe6e9;"
                    + "-fx-background-radius: 6;"
                    + "-fx-padding: 12;"
            );
        }
    }

    private void updateCardSelection() {

        for (javafx.scene.Node node : cardsBox.getChildren()) {

            if (node instanceof Label card) {

                applyCardStyle(card, false);
            }
        }
    }

    // =========================
    // TOMBOL HAPUS
    // =========================

    @FXML
    private void handleDelete() {

        if (manager == null || selectedCharacter == null) {
            return;
        }

        String name = selectedCharacter.getName();

        boolean removed = manager.removeCharacter(name);

        if (removed) {

            selectedCharacter = null;

            refreshList();

            showSuccess(
                    "Karakter " + name + " berhasil dihapus."
            );

        } else {

            showError(
                    "Karakter tidak ditemukan.",
                    deleteButton
            );
        }
    }

    private void updateDeleteButton() {

        if (deleteButton != null) {
            deleteButton.setDisable(selectedCharacter == null);
        }
    }

    // =========================
    // PESAN ERROR DAN SUKSES
    // =========================

    private void showError(String text, Control source) {

        messageLabel.setText(text);

        messageLabel.setStyle(
                "-fx-text-fill: #d63031;"
        );

        source.setStyle(
                "-fx-border-color: #d63031;"
                + "-fx-border-width: 2;"
        );

        source.requestFocus();
    }

    private void showSuccess(String text) {

        messageLabel.setText(text);

        messageLabel.setStyle(
                "-fx-text-fill: #0a8f6a;"
        );
    }

    private void clearMessage() {

        messageLabel.setText(" ");

        messageLabel.setStyle("");

        nameField.setStyle("");

        levelSpinner.setStyle("");
    }
}

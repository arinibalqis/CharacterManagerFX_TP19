package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import javafx.beans.value.ChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

import java.util.List;

public class CharacterController {
    @FXML private TextField nameField;
    @FXML private ComboBox<String> filterCombo;
    @FXML private ComboBox<CharacterType> roleCombo;
    @FXML private Spinner<Integer> levelSpinner;
    @FXML private Label nameCounter;
    @FXML private Label errorLabel;
    @FXML private Label headerLabel;
    @FXML private Label detailLabel;
    @FXML private Button saveButton;
    @FXML private Button deleteButton;
    @FXML private FlowPane characterContainer;

    private final CharacterManager characterManager = new CharacterManager();
    private VBox selectedCard;
    private String selectedCharacterName;

    @FXML
    private void initialize() {
        roleCombo.getItems().setAll(CharacterType.values());
        filterCombo.getItems().setAll(
                "Semua Role", "WARRIOR", "MAGE", "ARCHER", "HEALER"
        );
        filterCombo.setValue("Semua Role");
        levelSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1)
        );

        nameField.setTextFormatter(new TextFormatter<String>(change ->
                change.getControlNewText().length() <= 20 ? change : null
        ));

        ChangeListener<String> nameListener = (observable, oldValue, newValue) -> {
            int length = newValue == null ? 0 : newValue.length();
            nameCounter.setText(length + "/20");
            saveButton.setDisable(newValue == null || newValue.trim().isEmpty());
            errorLabel.setText("");
        };
        nameField.textProperty().addListener(nameListener);

        resetForm();
        refreshList();
    }

    @FXML
    private void handleSave(ActionEvent event) {
        String name = nameField.getText() == null ? "" : nameField.getText().trim();
        if (!validateName(name)) {
            return;
        }

        CharacterType type = roleCombo.getValue();
        if (type == null) {
            errorLabel.setText("Silakan pilih role karakter.");
            return;
        }

        try {
            Character character = new Character(name, type, levelSpinner.getValue());
            if (!characterManager.addCharacter(character)) {
                errorLabel.setText("Nama karakter sudah digunakan.");
                return;
            }

            resetForm();
            clearSelection();
            applyCurrentFilter();
            errorLabel.setText("Karakter berhasil disimpan.");
        } catch (IllegalArgumentException exception) {
            errorLabel.setText(exception.getMessage());
        }
    }

    private boolean validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            errorLabel.setText("Nama tidak boleh kosong.");
            return false;
        }
        if (name.trim().length() > 20) {
            errorLabel.setText("Nama maksimal 20 karakter.");
            return false;
        }
        return true;
    }

    @FXML
    private void handleNameKey(KeyEvent event) {
        if (event.getCode() == KeyCode.ESCAPE) {
            resetForm();
            clearSelection();
            errorLabel.setText("");
            event.consume();
        } else if (event.getCode() == KeyCode.ENTER && !saveButton.isDisabled()) {
            handleSave(new ActionEvent());
            event.consume();
        }
    }

    private void resetForm() {
        nameField.clear();
        roleCombo.getSelectionModel().clearSelection();
        levelSpinner.getValueFactory().setValue(1);
    }

    @FXML
    private void handleFilter(ActionEvent event) {
        if (filterCombo == null || filterCombo.getValue() == null
                || "Semua Role".equals(filterCombo.getValue())) {
            refreshList();
            return;
        }

        try {
            CharacterType type = CharacterType.valueOf(filterCombo.getValue());
            displayCharacters(characterManager.findByType(type));
        } catch (IllegalArgumentException exception) {
            refreshList();
        }
    }

    @FXML
    private void handleShowAll(ActionEvent event) {
        filterCombo.setValue("Semua Role");
        refreshList();
    }

    private void applyCurrentFilter() {
        handleFilter(new ActionEvent());
    }

    private void refreshList() {
        displayCharacters(characterManager.getAllCharacters());
    }

    private void displayCharacters(List<Character> characters) {
        characterContainer.getChildren().clear();
        headerLabel.setText(
                characters.size() + " dari " + characterManager.getTotalCharacters()
        );
        for (Character character : characters) {
            characterContainer.getChildren().add(createCharacterCard(character));
        }
    }

    private VBox createCharacterCard(Character character) {
        Label nameLabel = new Label(character.getName());
        Label roleLabel = new Label("Role: " + character.getType());
        Label levelLabel = new Label("Level: " + character.getLevel());
        nameLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        VBox card = new VBox(8, nameLabel, roleLabel, levelLabel);
        card.setPrefSize(180, 105);
        card.setStyle(normalCardStyle());

        card.setOnMouseEntered(event -> {
            if (card != selectedCard) card.setStyle(hoverCardStyle());
        });
        card.setOnMouseExited(event -> {
            if (card != selectedCard) card.setStyle(normalCardStyle());
        });
        card.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                if (card != selectedCard) selectCard(card, character);
                nameField.setText(character.getName());
                nameField.requestFocus();
                nameField.positionCaret(nameField.getText().length());
            } else if (card == selectedCard) {
                clearSelection();
            } else {
                selectCard(card, character);
            }
        });
        return card;
    }

    private void selectCard(VBox card, Character character) {
        if (selectedCard != null) selectedCard.setStyle(normalCardStyle());
        selectedCard = card;
        selectedCharacterName = character.getName();
        selectedCard.setStyle(selectedCardStyle());
        detailLabel.setText(
                "Nama: " + character.getName()
                + " | Role: " + character.getType()
                + " | Level: " + character.getLevel()
        );
        deleteButton.setDisable(false);
    }

    private void clearSelection() {
        if (selectedCard != null) selectedCard.setStyle(normalCardStyle());
        selectedCard = null;
        selectedCharacterName = null;
        detailLabel.setText("Belum ada karakter yang dipilih.");
        deleteButton.setDisable(true);
    }

    @FXML
    private void handleDelete(ActionEvent event) {
        if (selectedCharacterName == null) return;

        boolean removed = characterManager.removeCharacter(selectedCharacterName);
        if (removed) {
            clearSelection();
            applyCurrentFilter();
            errorLabel.setText("Karakter berhasil dihapus.");
        } else {
            errorLabel.setText("Karakter gagal dihapus.");
        }
    }

    private String normalCardStyle() {
        return "-fx-background-color: #fffffa;"
                + "-fx-border-color: #7fc09a;"
                + "-fx-border-width: 1.5;"
                + "-fx-border-radius: 10;"
                + "-fx-background-radius: 10;"
                + "-fx-padding: 12;";
    }

    private String hoverCardStyle() {
        return "-fx-background-color: #e8f3ef;"
                + "-fx-border-color: #2c727c;"
                + "-fx-border-width: 2;"
                + "-fx-border-radius: 10;"
                + "-fx-background-radius: 10;"
                + "-fx-padding: 12;";
    }

    private String selectedCardStyle() {
        return "-fx-background-color: #dcefeb;"
                + "-fx-border-color: #2c727c;"
                + "-fx-border-width: 3;"
                + "-fx-border-radius: 10;"
                + "-fx-background-radius: 10;"
                + "-fx-padding: 12;";
    }
}

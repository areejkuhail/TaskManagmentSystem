package com.jobapp.jobapplicationsystem;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.scene.text.Font;

import java.io.*;
import java.net.URL;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.Random;
import java.util.ResourceBundle;

public class PrimaryController implements Initializable {

    // ── Personal Info ──────────────────────────────
    @FXML private TextField txtFullName;
    @FXML private TextField txtAddress;
    @FXML private TextField txtPhone;
    @FXML private RadioButton rbSingle;
    @FXML private RadioButton rbMarried;
    @FXML private RadioButton rbDivorced;
    private ToggleGroup maritalGroup = new ToggleGroup();
    @FXML private DatePicker dateBirthdate;

    // ── Image ──────────────────────────────────────
    @FXML private ImageView imgApplicant;

    // ── Skills ─────────────────────────────────────
    @FXML private ListView<String> listAvailable;
    @FXML private ListView<String> listSelected;

    // ── Cover Letter ───────────────────────────────
    @FXML private TextArea txtCoverLetter;

    // ── Slider & Color ─────────────────────────────
    @FXML private Slider sliderFont;
    @FXML private ColorPicker colorPicker;

    // ── Root layout ────────────────────────────────
    @FXML private VBox rootLayout;

    // ── State ──────────────────────────────────────
    private String currentFontFamily = "Arial";
    private double currentFontSize   = 14;
    private String currentFontStyle  = "Regular";
    private File   selectedImageFile = null;

    // ──────────────────────────────────────────────
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        initSkills();
        initDatePicker();
        initSlider();
        rbSingle.setToggleGroup(maritalGroup);
rbMarried.setToggleGroup(maritalGroup);
rbDivorced.setToggleGroup(maritalGroup);
    }

    private void initSkills() {
        ObservableList<String> skills = FXCollections.observableArrayList(
            "Java", "Python", "JavaScript", "C++", "SQL",
            "HTML/CSS", "React", "Spring Boot", "Machine Learning",
            "Android Development", "iOS Development", "DevOps"
        );
        listAvailable.setItems(skills);
        listSelected.setItems(FXCollections.observableArrayList());
    }

    private void initDatePicker() {
        dateBirthdate.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
              if (date.isAfter(LocalDate.of(2009, 12, 31))) {
                    setDisable(true);
                    setStyle("-fx-background-color: #ffcccc;");
                }
            }
        });
    }

    private void initSlider() {
        sliderFont.setMin(10);
        sliderFont.setMax(30);
        sliderFont.setValue(14);
        sliderFont.valueProperty().addListener((obs, oldVal, newVal) -> {
            txtCoverLetter.setStyle("-fx-font-size: " + newVal.intValue() + "px;");
        });
    }

    // ── Upload Image ───────────────────────────────
    @FXML
    private void handleUploadImage(ActionEvent event) {
        FileChooser fc = new FileChooser();
        fc.setTitle("Select Applicant Image");
        fc.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );
        File file = fc.showOpenDialog(rootLayout.getScene().getWindow());
        if (file != null) {
            selectedImageFile = file;
            imgApplicant.setImage(new Image(file.toURI().toString()));
        }
    }

    // ── Skills Transfer ────────────────────────────
    @FXML
    private void handleMoveToSelected(ActionEvent event) {
        String skill = listAvailable.getSelectionModel().getSelectedItem();
        if (skill != null) {
            listAvailable.getItems().remove(skill);
            listSelected.getItems().add(skill);
        }
    }

    @FXML
    private void handleMoveToAvailable(ActionEvent event) {
        String skill = listSelected.getSelectionModel().getSelectedItem();
        if (skill != null) {
            listSelected.getItems().remove(skill);
            listAvailable.getItems().add(skill);
        }
    }

    // ── Cover Letter ───────────────────────────────
    @FXML
    private void handleUploadCoverLetter(ActionEvent event) {
        FileChooser fc = new FileChooser();
        fc.setTitle("Select Cover Letter");
        fc.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Text Files", "*.txt")
        );
        File file = fc.showOpenDialog(rootLayout.getScene().getWindow());
        if (file != null) {
            try {
                String content = new String(Files.readAllBytes(file.toPath()));
                txtCoverLetter.setText(content);
            } catch (IOException e) {
                showAlert(Alert.AlertType.ERROR, "Error", "Could not read file:\n" + e.getMessage());
            }
        }
    }

    // ── Color Picker ───────────────────────────────
    @FXML
    private void handleColorChange(ActionEvent event) {
        Color c = colorPicker.getValue();
        String hex = String.format("#%02X%02X%02X",
            (int)(c.getRed()   * 255),
            (int)(c.getGreen() * 255),
            (int)(c.getBlue()  * 255));
        rootLayout.setStyle("-fx-background-color: " + hex + ";");
    }

    // ── Menu: File ─────────────────────────────────
    @FXML
    private void handleExit(ActionEvent event) {
        System.exit(0);
    }

    // ── Menu: Appearance ───────────────────────────
    @FXML private void handleFontArial(ActionEvent e)         { currentFontFamily = "Arial";           applyFont(); }
    @FXML private void handleFontTimesNewRoman(ActionEvent e) { currentFontFamily = "Times New Roman"; applyFont(); }
    @FXML private void handleFontCourierNew(ActionEvent e)    { currentFontFamily = "Courier New";     applyFont(); }

    @FXML private void handleFontSize12(ActionEvent e) { currentFontSize = 12; applyFont(); }
    @FXML private void handleFontSize16(ActionEvent e) { currentFontSize = 16; applyFont(); }
    @FXML private void handleFontSize20(ActionEvent e) { currentFontSize = 20; applyFont(); }

    @FXML private void handleFontStyleNormal(ActionEvent e) { currentFontStyle = "Regular"; applyFont(); }
    @FXML private void handleFontStyleBold(ActionEvent e)   { currentFontStyle = "Bold";    applyFont(); }
    @FXML private void handleFontStyleItalic(ActionEvent e) { currentFontStyle = "Italic";  applyFont(); }

    private void applyFont() {
        rootLayout.setStyle(
            "-fx-font-family: '" + currentFontFamily + "';" +
            "-fx-font-size: " + currentFontSize + "px;"
        );
    }

    // ── Menu: Help ─────────────────────────────────
    @FXML
    private void handleAbout(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText("Job Application System");
        alert.setContentText(
            "Application Name : Job Application System\n\n" +
            "Purpose          : Allows applicants to submit\n" +
            "                   job applications via desktop.\n\n" +
            "Developer        : Your Name Here"
        );
        alert.showAndWait();
    }

    // ── Save ───────────────────────────────────────
    @FXML
    private void handleSave(ActionEvent event) {
        System.out.println("Save button clicked!");
        if (!validate()) return;

        String name        = txtFullName.getText().trim();
        String address     = txtAddress.getText().trim();
        String phone       = txtPhone.getText().trim();
        String marital     = ((RadioButton) maritalGroup.getSelectedToggle()).getText();
        LocalDate birthdate = dateBirthdate.getValue();
        String coverLetter = txtCoverLetter.getText().trim();

        StringBuilder sb = new StringBuilder();
        sb.append("=== Job Application ===\n\n");
        sb.append("Full Name     : ").append(name).append("\n");
        sb.append("Address       : ").append(address).append("\n");
        sb.append("Phone         : ").append(phone).append("\n");
        sb.append("Marital Status: ").append(marital).append("\n");
        sb.append("Birthdate     : ").append(birthdate.toString()).append("\n");
        sb.append("Image         : ").append(
            selectedImageFile != null ? selectedImageFile.getAbsolutePath() : "N/A"
        ).append("\n");
        sb.append("\nSelected Skills:\n");
        for (String skill : listSelected.getItems()) {
            sb.append("  - ").append(skill).append("\n");
        }
        sb.append("\nCover Letter:\n").append(coverLetter).append("\n");

        int rand = new Random().nextInt(90000) + 10000;
        String fileName = name.replaceAll("\\s+", "_") + "_" + rand + ".txt";

        try (FileWriter fw = new FileWriter(fileName)) {
            fw.write(sb.toString());
            showAlert(Alert.AlertType.INFORMATION, "Success",
                "Application saved!\nFile: " + fileName);
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Save Error",
                "Could not save file:\n" + e.getMessage());
        }
    }

    // ── Validation ─────────────────────────────────
    private boolean validate() {
        if (txtFullName.getText().trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Full Name must not be empty."); return false;
        }
        if (txtAddress.getText().trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Address must not be empty."); return false;
        }
        if (txtPhone.getText().trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Phone must not be empty."); return false;
        }
        if (!txtPhone.getText().trim().matches("[0-9+\\-\\s()]{7,15}")) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Phone contains invalid characters."); return false;
        }
        if (maritalGroup.getSelectedToggle() == null) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select Marital Status."); return false;
        }
        if (dateBirthdate.getValue() == null) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select Birthdate."); return false;
        }
        if (selectedImageFile == null) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please upload a profile image."); return false;
        }
        if (listSelected.getItems().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please select at least one skill."); return false;
        }
        if (txtCoverLetter.getText().trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Cover Letter must not be empty."); return false;
        }
        return true;
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
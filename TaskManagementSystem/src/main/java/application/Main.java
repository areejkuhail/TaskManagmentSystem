/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package application;

import controller.MainController;
import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.*;

import java.util.List;
import java.util.Map;

public class Main extends Application {

    private MainController controller = new MainController();


    private TextField titleField = new TextField();
    private TextField statusField = new TextField();
    private TextField addedByField = new TextField();
    private TextField dateField = new TextField();

 
    private TextArea outputArea = new TextArea();

   
    private ListView<String> listView = new ListView<>();

 
    private Label totalLabel = new Label();

   
    private String currentFont = "Arial";
    private double currentSize = 14;
    private boolean isBold = false;
    private boolean isItalic = false;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Task Management System");

      
        MenuBar menuBar = buildMenuBar(primaryStage);

        
        VBox leftPane = buildLeftPane();

        
        VBox centerPane = buildCenterPane();

       
        VBox rightPane = buildRightPane();

        
        VBox bottomPane = new VBox(5,
                new Label("Output / Results:"),
                outputArea
        );
        outputArea.setPrefHeight(120);
        outputArea.setEditable(false);
        outputArea.setStyle("-fx-font-size: 13px;");
        bottomPane.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setTop(menuBar);
        root.setLeft(leftPane);
        root.setCenter(centerPane);
        root.setRight(rightPane);
        root.setBottom(bottomPane);
        root.setStyle("-fx-background-color: #f0f4f8;");

        refreshListView();
        updateTotal();

        Scene scene = new Scene(root, 1100, 650);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

  
    private VBox buildLeftPane() {
        Label header = new Label("📋 All Tasks");
        header.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        totalLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #555;");

        listView.setPrefWidth(310);
        listView.setPrefHeight(450);

        VBox pane = new VBox(10, header, totalLabel, listView);
        pane.setPadding(new Insets(15));
        pane.setStyle("-fx-background-color: #ffffff; -fx-border-color: #dce3ea; -fx-border-width: 0 1 0 0;");
        return pane;
    }

    // ========== CENTER PANE (Add Task Form) ==========
    private VBox buildCenterPane() {
        Label header = new Label("➕ Add New Task");
        header.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        titleField.setPromptText("Enter task title");
        statusField.setPromptText("open / closed");
        addedByField.setPromptText("Name of contributor");
        dateField.setPromptText("YYYY-MM-DD");

        Button addBtn = new Button("Add Task");
        addBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 14px; -fx-cursor: hand;");
        addBtn.setPrefWidth(200);
        addBtn.setOnAction(e -> handleAddTask());

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(14);
        grid.setPadding(new Insets(15));

        grid.add(styledLabel("Title:"), 0, 0);        grid.add(titleField, 1, 0);
        grid.add(styledLabel("Status:"), 0, 1);       grid.add(statusField, 1, 1);
        grid.add(styledLabel("Added By:"), 0, 2);     grid.add(addedByField, 1, 2);
        grid.add(styledLabel("Date:"), 0, 3);         grid.add(dateField, 1, 3);
        grid.add(addBtn, 1, 4);

        titleField.setPrefWidth(210);
        statusField.setPrefWidth(210);
        addedByField.setPrefWidth(210);
        dateField.setPrefWidth(210);

        VBox pane = new VBox(15, header, grid);
        pane.setPadding(new Insets(15));
        pane.setStyle("-fx-background-color: #ffffff;");
        return pane;
    }

  
    private VBox buildRightPane() {
        Label header = new Label(" Analysis");
        header.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #2c3e80;");

        Button btnByAli     = makeAnalysisBtn("Tasks by Ali (sorted by ID)");
        Button btnEarliest  = makeAnalysisBtn("Earliest 4 Tasks");
        Button btnStartsA   = makeAnalysisBtn("7-Letter Titles Starting 'A'");
        Button btnMostActive= makeAnalysisBtn("Most Active Contributor");
        Button btnStatus    = makeAnalysisBtn("Open vs Closed Count");
        Button btnBySami    = makeAnalysisBtn("Tasks Count by Sami");

        btnByAli.setOnAction(e -> {
            List<String> titles = controller.getTasksByUser("Ali");
            outputArea.setText("Tasks by Ali (sorted by ID):\n" +
                    (titles.isEmpty() ? "No tasks found." : String.join("\n", titles)));
        });

        btnEarliest.setOnAction(e -> {
            var tasks = controller.getEarliestFourTasks();
            StringBuilder sb = new StringBuilder("Earliest 4 Tasks:\n");
            tasks.forEach(t -> sb.append(t).append("\n"));
            outputArea.setText(sb.toString());
        });

        btnStartsA.setOnAction(e -> {
            List<String> found = controller.getTasksStartingWithA();
            outputArea.setText("7-Letter Titles Starting with 'A':\n" +
                    (found.isEmpty() ? "No matches found." : String.join("\n", found)));
        });

        btnMostActive.setOnAction(e -> {
            outputArea.setText("Most Active Contributor:\n" + controller.getMostActiveUser());
        });

        btnStatus.setOnAction(e -> {
            Map<String, Long> counts = controller.getStatusCount();
            outputArea.setText("Task Status Count:\n" +
                    "Open:   " + counts.get("open") + "\n" +
                    "Closed: " + counts.get("closed"));
        });

        btnBySami.setOnAction(e -> {
            long count = controller.countTasksByUser("Sami");
            outputArea.setText("Tasks added by Sami: " + count);
        });

        VBox pane = new VBox(10, header,
                btnByAli, btnEarliest, btnStartsA,
                btnMostActive, btnStatus, btnBySami);
        pane.setPadding(new Insets(15));
        pane.setStyle("-fx-background-color: #f7f9fc; -fx-border-color: #dce3ea; -fx-border-width: 0 0 0 1;");
        return pane;
    }

    // ========== MENU BAR ==========
    private MenuBar buildMenuBar(Stage stage) {
        MenuBar menuBar = new MenuBar();

        // File Menu
        Menu fileMenu = new Menu("File");
        MenuItem exitItem = new MenuItem("Exit");
        exitItem.setOnAction(e -> stage.close());
        fileMenu.getItems().add(exitItem);

        // Appearance Menu
        Menu appearMenu = new Menu("Appearance");

        // Font Family submenu
        Menu fontFamilyMenu = new Menu("Font Family");
        for (String font : new String[]{"Arial", "Times New Roman", "Courier New", "Verdana"}) {
            MenuItem item = new MenuItem(font);
            item.setOnAction(e -> { currentFont = font; applyFont(stage); });
            fontFamilyMenu.getItems().add(item);
        }

        // Font Size submenu
        Menu fontSizeMenu = new Menu("Font Size");
        for (int size : new int[]{12, 14, 16, 18, 20}) {
            MenuItem item = new MenuItem(size + "px");
            item.setOnAction(e -> { currentSize = size; applyFont(stage); });
            fontSizeMenu.getItems().add(item);
        }

        // Font Style submenu
        Menu fontStyleMenu = new Menu("Font Style");
        MenuItem boldItem = new MenuItem("Bold");
        boldItem.setOnAction(e -> { isBold = !isBold; applyFont(stage); });
        MenuItem italicItem = new MenuItem("Italic");
        italicItem.setOnAction(e -> { isItalic = !isItalic; applyFont(stage); });
        fontStyleMenu.getItems().addAll(boldItem, italicItem);

        appearMenu.getItems().addAll(fontFamilyMenu, fontSizeMenu, fontStyleMenu);

        // Help Menu
        Menu helpMenu = new Menu("Help");
        MenuItem aboutItem = new MenuItem("About");
        aboutItem.setOnAction(e -> showAboutDialog());
        helpMenu.getItems().add(aboutItem);

        menuBar.getMenus().addAll(fileMenu, appearMenu, helpMenu);
        return menuBar;
    }

    // ========== HELPERS ==========

    private void handleAddTask() {
        String result = controller.addTask(
                titleField.getText(),
                statusField.getText(),
                addedByField.getText(),
                dateField.getText()
        );

        if (result.equals("Success")) {
            showAlert(Alert.AlertType.INFORMATION, "Task Added", "Task added successfully!");
            titleField.clear(); statusField.clear();
            addedByField.clear(); dateField.clear();
            refreshListView();
            updateTotal();
        } else {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", result);
        }
    }

    private void refreshListView() {
        listView.getItems().clear();
        controller.getTaskList().forEach(t -> listView.getItems().add(t.toString()));
    }

    private void updateTotal() {
        totalLabel.setText("Total Tasks: " + controller.getTotalCount());
    }

    private void applyFont(Stage stage) {
        String weight = isBold ? "bold" : "normal";
        String style = isItalic ? "italic" : "normal";
        String css = "-fx-font-family: '" + currentFont + "';" +
                     "-fx-font-size: " + currentSize + "px;" +
                     "-fx-font-weight: " + weight + ";" +
                     "-fx-font-style: " + style + ";";
        stage.getScene().getRoot().setStyle("-fx-background-color: #f0f4f8; " + css);
    }

    private void showAboutDialog() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText("Task Management System");
        alert.setContentText("Version: 1.0\nCourse: Programming III Lab – CSCI 2108\nInstructor: Aya N. Alharazin\nDeveloped using JavaFX");
        alert.showAndWait();
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private Label styledLabel(String text) {
        Label l = new Label(text);
        l.setStyle("-fx-font-weight: bold; -fx-font-size: 13px; -fx-text-fill: #2c3e50;");
        return l;
    }

    private Button makeAnalysisBtn(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(210);
        btn.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-font-size: 12.5px; -fx-cursor: hand;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 12.5px; -fx-cursor: hand;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-font-size: 12.5px; -fx-cursor: hand;"));
        return btn;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
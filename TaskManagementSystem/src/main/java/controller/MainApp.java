package controller;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import model.Task;
import util.CSVHandler;
import util.InputValidator;
import util.TaskAnalyzer;

import java.util.List;

public class MainApp extends Application {

    // --- البيانات ---
    private List<Task> tasks;
    private ObservableList<String> displayList;

    // --- مكونات الواجهة ---
    private ListView<String> taskListView;
    private Label totalTasksLabel;
    private TextArea resultArea;

    // --- الألوان ---
    private static final String PRIMARY   = "#2563EB";
    private static final String ACCENT    = "#3B82F6";
    private static final String BG_MAIN   = "#F8FAFC";
    private static final String BG_CARD   = "#FFFFFF";
    private static final String BG_INPUT  = "#F1F5F9";
    private static final String BORDER    = "#E2E8F0";
    private static final String TEXT_MAIN = "#1E293B";
    private static final String TEXT_SUB  = "#64748B";
    private static final String SUCCESS   = "#16A34A";
    private static final String DANGER    = "#DC2626";

    @Override
    public void start(Stage primaryStage) {
        // تحميل المهام من ملف CSV عند بدء التشغيل
        tasks = CSVHandler.loadTasks();
        displayList = FXCollections.observableArrayList();
        refreshDisplayList();

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + BG_MAIN + ";");

        root.setTop(buildMenuBar());
        root.setLeft(buildAddTaskPanel());
        root.setCenter(buildCenterPanel());
        root.setBottom(buildAnalysisPanel());

        Scene scene = new Scene(root, 1280, 800);
        primaryStage.setTitle("Task Management System");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(900);
        primaryStage.setMinHeight(650);
        primaryStage.show();
    }

    // --- بناء شريط القوائم ---
    private MenuBar buildMenuBar() {
        MenuBar menuBar = new MenuBar();
        menuBar.setStyle(
            "-fx-background-color: " + BG_CARD + ";" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-width: 0 0 1 0;" +
            "-fx-padding: 2 0;"
        );

        // قائمة File
        Menu fileMenu = new Menu("File");
        MenuItem exitItem = new MenuItem("Exit");
        exitItem.setOnAction(e -> System.exit(0));
        fileMenu.getItems().add(exitItem);

        // قائمة Appearance
        Menu appearanceMenu = new Menu("Appearance");

        // خيارات نوع الخط
        Menu fontFamilyMenu = new Menu("Font Family");
        String[] families = {"Segoe UI", "Arial", "Verdana", "Courier New"};
        for (String family : families) {
            MenuItem item = new MenuItem(family);
            item.setOnAction(e -> applyFont(family));
            fontFamilyMenu.getItems().add(item);
        }

        // خيارات حجم الخط
        Menu fontSizeMenu = new Menu("Font Size");
        int[] sizes = {11, 12, 13, 14, 16, 18};
        for (int size : sizes) {
            MenuItem item = new MenuItem(size + "px");
            item.setOnAction(e -> applySize(size));
            fontSizeMenu.getItems().add(item);
        }

        // خيارات نمط الخط
        MenuItem boldItem   = new MenuItem("Toggle Bold");
        MenuItem italicItem = new MenuItem("Toggle Italic");
        boldItem.setOnAction(e   -> taskListView.refresh());
        italicItem.setOnAction(e -> taskListView.refresh());

        appearanceMenu.getItems().addAll(fontFamilyMenu, fontSizeMenu, boldItem, italicItem);

        // قائمة Help
        Menu helpMenu = new Menu("Help");
        MenuItem aboutItem = new MenuItem("About");
        aboutItem.setOnAction(e -> showAboutDialog());
        helpMenu.getItems().add(aboutItem);

        menuBar.getMenus().addAll(fileMenu, appearanceMenu, helpMenu);
        return menuBar;
    }

    // --- بناء لوحة إضافة المهمة على اليسار ---
    private VBox buildAddTaskPanel() {
        VBox panel = new VBox(14);
        panel.setPadding(new Insets(28, 22, 28, 22));
        panel.setPrefWidth(240);
        panel.setStyle(
            "-fx-background-color: " + BG_CARD + ";" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-width: 0 1 0 0;"
        );

        Label heading = new Label("Add New Task");
        heading.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        heading.setTextFill(Color.web(TEXT_MAIN));

        Separator sep = new Separator();
        sep.setStyle("-fx-background-color: " + BORDER + ";");

        // حقول الإدخال
        TextField titleField   = styledField("Task Title");
        TextField statusField  = styledField("open / closed");
        TextField addedByField = styledField("Added By");
        TextField dateField    = styledField("yyyy-MM-dd");

        // زر الإضافة
        Button addBtn = new Button("+ Add Task");
        addBtn.setMaxWidth(Double.MAX_VALUE);
        addBtn.setStyle(
            "-fx-background-color: " + PRIMARY + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 10 14;" +
            "-fx-font-size: 13;" +
            "-fx-font-weight: bold;" +
            "-fx-cursor: hand;"
        );
        addBtn.setOnMouseEntered(e -> addBtn.setStyle(
            "-fx-background-color: #1D4ED8;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 10 14;" +
            "-fx-font-size: 13;" +
            "-fx-font-weight: bold;" +
            "-fx-cursor: hand;"
        ));
        addBtn.setOnMouseExited(e -> addBtn.setStyle(
            "-fx-background-color: " + PRIMARY + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 10 14;" +
            "-fx-font-size: 13;" +
            "-fx-font-weight: bold;" +
            "-fx-cursor: hand;"
        ));
        addBtn.setOnAction(e -> handleAddTask(
                titleField.getText(), statusField.getText(),
                addedByField.getText(), dateField.getText(),
                titleField, statusField, addedByField, dateField));

        panel.getChildren().addAll(
            heading, sep,
            fieldLabel("Title"),         titleField,
            fieldLabel("Status"),        statusField,
            fieldLabel("Added By"),      addedByField,
            fieldLabel("Creation Date"), dateField,
            addBtn
        );
        return panel;
    }

    // --- بناء اللوحة الوسطى لعرض المهام ---
    private VBox buildCenterPanel() {
        VBox panel = new VBox(12);
        panel.setPadding(new Insets(24, 20, 10, 20));
        panel.setStyle("-fx-background-color: " + BG_MAIN + ";");

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(0, 0, 12, 0));

        Label title = new Label("All Tasks");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        title.setTextFill(Color.web(TEXT_MAIN));

        // عرض العدد الكلي كـ badge
        totalTasksLabel = new Label();
        totalTasksLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        totalTasksLabel.setTextFill(Color.web("white"));
        totalTasksLabel.setPadding(new Insets(4, 12, 4, 12));
        totalTasksLabel.setStyle(
            "-fx-background-color: " + PRIMARY + ";" +
            "-fx-background-radius: 20;"
        );
        updateTotalLabel();

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        header.getChildren().addAll(title, spacer, totalTasksLabel);

        // قائمة عرض المهام مع تنسيق الخلايا
        taskListView = new ListView<>(displayList);
        taskListView.setStyle(
            "-fx-background-color: " + BG_CARD + ";" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-radius: 10;" +
            "-fx-background-radius: 10;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 8, 0, 0, 2);"
        );
        taskListView.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("-fx-background-color: transparent;");
                } else {
                    setText(item);
                    setFont(Font.font("Segoe UI", 13));
                    // المهام المغلقة بلون رمادي والمفتوحة بلون داكن
                    setTextFill(item.contains("closed")
                            ? Color.web(TEXT_SUB)
                            : Color.web(TEXT_MAIN));
                    setStyle(
                        "-fx-background-color: " + BG_CARD + ";" +
                        "-fx-padding: 10 14;" +
                        "-fx-border-color: transparent transparent " + BORDER + " transparent;" +
                        "-fx-border-width: 1;"
                    );
                }
            }
        });
        VBox.setVgrow(taskListView, Priority.ALWAYS);

        panel.getChildren().addAll(header, taskListView);
        return panel;
    }

    // --- بناء لوحة التحليل في الأسفل ---
    private VBox buildAnalysisPanel() {
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(14, 20, 20, 20));
        panel.setStyle(
            "-fx-background-color: " + BG_CARD + ";" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-width: 1 0 0 0;"
        );

        Label heading = new Label("Task Analysis");
        heading.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        heading.setTextFill(Color.web(TEXT_MAIN));

        // أزرار التحليل
        HBox btnRow = new HBox(8);
        btnRow.setAlignment(Pos.CENTER_LEFT);

        Button btnAli        = analysisBtn("Tasks by Ali",         "#7C3AED");
        Button btnEarliest   = analysisBtn("Earliest 4",           "#2563EB");
        Button btnAPattern   = analysisBtn("Starts A + 7 letters", "#16A34A");
        Button btnMostActive = analysisBtn("Most Active User",      "#DB2777");
        Button btnStatus     = analysisBtn("Open / Closed",         "#0891B2");
        Button btnSami       = analysisBtn("Tasks by Sami",         "#EA580C");

        // ربط الأزرار بالدوال
        btnAli.setOnAction(e        -> showTasksByUser("Ali"));
        btnEarliest.setOnAction(e   -> showEarliest4());
        btnAPattern.setOnAction(e   -> showAPattern());
        btnMostActive.setOnAction(e -> showMostActive());
        btnStatus.setOnAction(e     -> showOpenClosedCount());
        btnSami.setOnAction(e       -> showTasksByUserCount("Sami"));

        btnRow.getChildren().addAll(
            btnAli, btnEarliest, btnAPattern,
            btnMostActive, btnStatus, btnSami
        );

        // منطقة عرض نتائج التحليل
        resultArea = new TextArea();
        resultArea.setEditable(false);
        resultArea.setPrefRowCount(4);
        resultArea.setStyle(
            "-fx-control-inner-background: " + BG_INPUT + ";" +
            "-fx-text-fill: " + TEXT_MAIN + ";" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;" +
            "-fx-font-size: 13;"
        );

        panel.getChildren().addAll(heading, btnRow, resultArea);
        return panel;
    }

    // --- معالجة إضافة مهمة جديدة ---
    private void handleAddTask(String title, String status, String addedBy, String date,
                               TextField tf, TextField sf, TextField af, TextField df) {
        // التحقق من صحة المدخلات
        String error = InputValidator.validate(title, status, addedBy, date);
        if (error != null) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", error);
            return;
        }
        // إنشاء المهمة وحفظها
        int nextId = tasks.stream().mapToInt(Task::getId).max().orElse(0) + 1;
        Task task = new Task(nextId, title.trim(), status.trim().toLowerCase(),
                addedBy.trim(), InputValidator.parseDate(date));
        tasks.add(task);
        CSVHandler.saveTask(task);
        refreshDisplayList();
        updateTotalLabel();
        // تفريغ الحقول بعد الإضافة
        tf.clear(); sf.clear(); af.clear(); df.clear();
        showAlert(Alert.AlertType.INFORMATION, "Success", "Task added successfully!");
    }

    // المتطلب 6: عرض مهام مستخدم معين مرتبة بالـ ID
    private void showTasksByUser(String user) {
        List<String> titles = TaskAnalyzer.getTasksByUser(tasks, user);
        if (titles.isEmpty()) {
            resultArea.setText("No tasks found for: " + user);
        } else {
            StringBuilder sb = new StringBuilder("Tasks by " + user + ":\n");
            titles.forEach(t -> sb.append("  • ").append(t).append("\n"));
            resultArea.setText(sb.toString());
        }
    }

    // المتطلب 7: عرض أقدم 4 مهام
    private void showEarliest4() {
        List<Task> earliest = TaskAnalyzer.getEarliestFourTasks(tasks);
        StringBuilder sb = new StringBuilder("Earliest 4 tasks:\n");
        earliest.forEach(t -> sb.append("  • [").append(t.getId()).append("] ")
                .append(t.getTitle()).append(" — ").append(t.getCreationDate()).append("\n"));
        resultArea.setText(sb.toString());
    }

    // المتطلب 8: عرض المهام التي تبدأ بـ A وطولها 7 أحرف
    private void showAPattern() {
        List<Task> matched = TaskAnalyzer.getTasksStartingWithAAndLength7(tasks);
        if (matched.isEmpty()) {
            resultArea.setText("No tasks found starting with 'A' and 7 letters.");
        } else {
            StringBuilder sb = new StringBuilder("Tasks starting with 'A' (7 letters):\n");
            matched.forEach(t -> sb.append("  • ").append(t.getTitle()).append("\n"));
            resultArea.setText(sb.toString());
        }
    }

    // المتطلب 9: عرض المستخدم الأكثر إضافة للمهام
    private void showMostActive() {
        String user = TaskAnalyzer.getMostActiveContributor(tasks);
        long count  = TaskAnalyzer.countTasksByUser(tasks, user);
        resultArea.setText("Most active user: " + user + " (" + count + " tasks)");
    }

    // المتطلب 10: عرض عدد المهام المفتوحة والمغلقة
    private void showOpenClosedCount() {
        long open   = TaskAnalyzer.countOpenTasks(tasks);
        long closed = TaskAnalyzer.countClosedTasks(tasks);
        resultArea.setText("Open tasks:   " + open +
                         "\nClosed tasks: " + closed +
                         "\nTotal:        " + tasks.size());
    }

    // المتطلب 11: عرض عدد مهام مستخدم معين
    private void showTasksByUserCount(String user) {
        long count = TaskAnalyzer.countTasksByUser(tasks, user);
        resultArea.setText("Tasks by " + user + ": " + count);
    }

    // --- تحديث قائمة العرض ---
    private void refreshDisplayList() {
        displayList.clear();
        tasks.forEach(t -> displayList.add(t.toString()));
    }

    // --- تحديث عدد المهام الكلي ---
    private void updateTotalLabel() {
        totalTasksLabel.setText("Total: " + tasks.size() + " tasks");
    }

    private void applyFont(String family) {
        taskListView.refresh();
    }

    private void applySize(double size) {
        taskListView.refresh();
    }

    // --- عرض نافذة About ---
    private void showAboutDialog() {
        showAlert(Alert.AlertType.INFORMATION, "About",
                "Task Management System\n" +
                "Version: 1.0\n" +
                "CSCI 2108 - Programming III Lab\n" +
                "Islamic University of Gaza\n" +
                "Instructor: Aya N. Alharazin");
    }

    // --- عرض نافذة تنبيه ---
    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // --- حقل إدخال منسق ---
    private TextField styledField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setStyle(
            "-fx-background-color: " + BG_INPUT + ";" +
            "-fx-text-fill: " + TEXT_MAIN + ";" +
            "-fx-prompt-text-fill: " + TEXT_SUB + ";" +
            "-fx-background-radius: 8;" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-radius: 8;" +
            "-fx-border-width: 1;" +
            "-fx-padding: 8 12;"
        );
        return tf;
    }

    // --- تسمية حقل منسقة ---
    private Label fieldLabel(String text) {
        Label l = new Label(text);
        l.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 11));
        l.setTextFill(Color.web(TEXT_SUB));
        return l;
    }

    // --- زر تحليل منسق ---
    private Button analysisBtn(String text, String color) {
        Button b = new Button(text);
        b.setStyle(
            "-fx-background-color: " + color + ";" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 20;" +
            "-fx-padding: 7 16;" +
            "-fx-font-size: 12;" +
            "-fx-cursor: hand;"
        );
        b.setOnMouseEntered(e -> b.setOpacity(0.85));
        b.setOnMouseExited(e  -> b.setOpacity(1.0));
        return b;
    }

    // --- نقطة البداية ---
    public static void main(String[] args) {
        launch(args);
    }
}
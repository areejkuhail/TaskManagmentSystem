module com.task.taskmanagementsystem {
    requires javafx.controls;
    requires java.base;

    opens controller to javafx.graphics;
    opens model to javafx.base;

    exports controller;
}
module com.example.realestate {
    requires javafx.controls;
    requires javafx.fxml;

    // ДОДАНО: Дозволяємо проєкту використовувати базу даних (JDBC)
    requires java.sql;

    // Відкриваємо головний пакет для JavaFX
    opens com.example.realestate to javafx.fxml;
    exports com.example.realestate;

    // ДОДАНО: Відкриваємо пакет моделі, щоб таблиця JavaFX могла зчитувати дані
    opens com.example.realestate.model to javafx.base;
    exports com.example.realestate.model;
}
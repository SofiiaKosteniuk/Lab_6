package com.example.realestate;

import com.example.realestate.data.*;
import com.example.realestate.model.RealEstate;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class HelloController {
    // Елементи форми додавання даних
    @FXML private TextField txtAddress, txtRooms, txtLivingArea, txtTotalArea, txtFloor, txtPrice, txtOwnerPhone;

    // Елементи форми пошуку
    @FXML private TextField txtSearchRooms, txtMinPrice, txtMaxPrice, txtMinArea;
    @FXML private CheckBox chkIsTotalArea;

    // Таблиця та її стовпці
    @FXML private TableView<RealEstate> tableRealEstate;
    @FXML private TableColumn<RealEstate, Integer> colId;
    @FXML private TableColumn<RealEstate, String> colAddress;
    @FXML private TableColumn<RealEstate, Integer> colRooms;
    @FXML private TableColumn<RealEstate, Double> colLivingArea;
    @FXML private TableColumn<RealEstate, Double> colTotalArea;
    @FXML private TableColumn<RealEstate, Integer> colFloor;
    @FXML private TableColumn<RealEstate, Double> colPrice;
    @FXML private TableColumn<RealEstate, String> colOwnerPhone;

    private Repository repository;
    private final ObservableList<RealEstate> observableList = FXCollections.observableArrayList();

    // Метод initialize викликається автоматично після завантаження FXML вікна
    @FXML
    public void initialize() {
        // Ініціалізуємо підключення до локального файлу БД "realestate_db"
        DataBaseConnector connector = new DataBaseConnector("realestate_db");
        repository = new DataBaseRepository(connector);

        // Зв'язуємо стовпці таблиці з полями нашого класу RealEstate за назвою геттерів
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colRooms.setCellValueFactory(new PropertyValueFactory<>("rooms"));
        colLivingArea.setCellValueFactory(new PropertyValueFactory<>("livingArea"));
        colTotalArea.setCellValueFactory(new PropertyValueFactory<>("totalArea"));
        colFloor.setCellValueFactory(new PropertyValueFactory<>("floor"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colOwnerPhone.setCellValueFactory(new PropertyValueFactory<>("ownerPhone"));

        // Виводимо на екран раніше збережені дані з файлу бази даних
        updateTable(repository.getAll());
    }

    // Допоміжний метод для оновлення вмісту таблиці
    private void updateTable(List<RealEstate> list) {
        observableList.clear();
        observableList.addAll(list);
        tableRealEstate.setItems(observableList);
    }

    // Дія при натисканні кнопки "Зберегти оголошення"
    @FXML
    protected void onAddClick() {
        try {
            // Зчитуємо дані, внесені ріелтором
            RealEstate estate = new RealEstate(
                    txtAddress.getText(),
                    Integer.parseInt(txtRooms.getText()),
                    Double.parseDouble(txtLivingArea.getText()),
                    Double.parseDouble(txtTotalArea.getText()),
                    Integer.parseInt(txtFloor.getText()),
                    Double.parseDouble(txtPrice.getText()),
                    txtOwnerPhone.getText()
            );

            // Записуємо у файл БД і оновлюємо таблицю на екрані
            if (repository.add(estate)) {
                updateTable(repository.getAll());
                clearInputFields();
            } else {
                showError("Помилка", "Не вдалося внести дані у файл бази даних.");
            }
        } catch (NumberFormatException e) {
            showError("Помилка введення", "Будь ласка, перевірте коректність числових значень (кімнат, площі, ціни).");
        }
    }

    // Дія при натисканні "Шукати за ціною" (Фільтрація №1 за Варіантом 9)
    @FXML
    protected void onSearchPriceClick() {
        try {
            int rooms = Integer.parseInt(txtSearchRooms.getText());
            double minPrice = Double.parseDouble(txtMinPrice.getText());
            double maxPrice = Double.parseDouble(txtMaxPrice.getText());

            List<RealEstate> results = repository.getByRoomsAndPriceRange(rooms, minPrice, maxPrice);
            updateTable(results);
        } catch (NumberFormatException e) {
            showError("Помилка пошуку", "Введіть кількість кімнат та мінімальну/максимальну ціну для пошуку.");
        }
    }

    // Дія при натисканні "Шукати за площею" (Фільтрація №2 за Варіантом 9)
    @FXML
    protected void onSearchAreaClick() {
        try {
            int rooms = Integer.parseInt(txtSearchRooms.getText());
            double minArea = Double.parseDouble(txtMinArea.getText());
            boolean isTotal = chkIsTotalArea.isSelected(); // Чи шукати саме за загальною площею

            List<RealEstate> results = repository.getByRoomsAndArea(rooms, minArea, isTotal);
            updateTable(results);
        } catch (NumberFormatException e) {
            showError("Помилка пошуку", "Введіть кількість кімнат та мінімальну орієнтовну площу.");
        }
    }

    // Дія при натисканні "Скинути фільтри" (Повертає всі раніше збережені дані)
    @FXML
    protected void onResetClick() {
        updateTable(repository.getAll());
        txtSearchRooms.clear();
        txtMinPrice.clear();
        txtMaxPrice.clear();
        txtMinArea.clear();
    }

    // Очищення текстових полів після успішного збереження
    private void clearInputFields() {
        txtAddress.clear();
        txtRooms.clear();
        txtLivingArea.clear();
        txtTotalArea.clear();
        txtFloor.clear();
        txtPrice.clear();
        txtOwnerPhone.clear();
    }

    // Допоміжне вікно для виведення помилок валідації
    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
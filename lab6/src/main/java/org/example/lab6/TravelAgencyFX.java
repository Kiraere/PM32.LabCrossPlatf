package org.example.lab6;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.List;
import java.util.stream.Collectors;

public class TravelAgencyFX extends Application {
    private DatabaseRepository repository = new DatabaseRepository();
    private TableView<TourRecord> table = new TableView<>();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Туристична агенція (JavaFX + SQL)");

        // --- Налаштування колонок таблиці ---
        TableColumn<TourRecord, String> clientCol = new TableColumn<>("Клієнт");
        clientCol.setCellValueFactory(new PropertyValueFactory<>("clientName"));

        TableColumn<TourRecord, String> tourCol = new TableColumn<>("Назва туру");
        tourCol.setCellValueFactory(new PropertyValueFactory<>("tourName"));

        TableColumn<TourRecord, Integer> durationCol = new TableColumn<>("Днів");
        durationCol.setCellValueFactory(new PropertyValueFactory<>("durationDays"));

        TableColumn<TourRecord, Double> costCol = new TableColumn<>("Вартість");
        costCol.setCellValueFactory(new PropertyValueFactory<>("cost"));

        TableColumn<TourRecord, String> paidCol = new TableColumn<>("Оплачено");
        paidCol.setCellValueFactory(new PropertyValueFactory<>("paidStatus"));

        table.getColumns().addAll(clientCol, tourCol, durationCol, costCol, paidCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        refreshTable();

        // --- Форма додавання нового туру ---
        TextField tfClient = new TextField(); tfClient.setPromptText("ПІБ клієнта");
        TextField tfTour = new TextField(); tfTour.setPromptText("Назва туру");
        TextField tfDuration = new TextField(); tfDuration.setPromptText("Тривалість");
        TextField tfCost = new TextField(); tfCost.setPromptText("Вартість");
        CheckBox cbPaid = new CheckBox("Оплачено");
        Button btnAdd = new Button("Додати тур");

        HBox addBox = new HBox(10, tfClient, tfTour, tfDuration, tfCost, cbPaid, btnAdd);
        addBox.setPadding(new Insets(10));

        btnAdd.setOnAction(e -> {
            try {
                repository.addTour(
                        tfClient.getText(),
                        tfTour.getText(),
                        Integer.parseInt(tfDuration.getText()),
                        Double.parseDouble(tfCost.getText()),
                        cbPaid.isSelected()
                );
                tfClient.clear(); tfTour.clear(); tfDuration.clear(); tfCost.clear(); cbPaid.setSelected(false);
                refreshTable();
            } catch (Exception ex) {
                showAlert("Помилка", "Перевірте правильність введених даних (числа у полях тривалості та вартості).");
            }
        });

        // --- Форма пошуку та аналітики ---
        TextField tfSearch = new TextField(); tfSearch.setPromptText("Введіть назву туру");
        Button btnSearch = new Button("Знайти та проаналізувати");
        Button btnReset = new Button("Скинути фільтр");

        HBox searchBox = new HBox(10, tfSearch, btnSearch, btnReset);
        searchBox.setPadding(new Insets(10));

        btnSearch.setOnAction(e -> analyzeTour(tfSearch.getText()));
        btnReset.setOnAction(e -> refreshTable());

        // --- Головний макет ---
        VBox root = new VBox(10, addBox, table, searchBox);
        root.setPadding(new Insets(10));

        primaryStage.setScene(new Scene(root, 800, 500));
        primaryStage.show();
    }

    private void refreshTable() {
        table.setItems(FXCollections.observableArrayList(repository.getAllTours()));
    }

    private void analyzeTour(String tourName) {
        if (tourName.isEmpty()) return;

        List<TourRecord> results = repository.searchToursByName(tourName);
        table.setItems(FXCollections.observableArrayList(results)); // Показуємо тільки знайдені в таблиці

        if (results.isEmpty()) {
            showAlert("Результат", "Турів з назвою '" + tourName + "' не знайдено.");
            return;
        }

        int count = results.size();
        double totalRevenue = results.stream().mapToDouble(TourRecord::getCost).sum();

        // Шукаємо боржників (хто не оплатив)
        String unpaidClients = results.stream()
                .filter(t -> !t.getIsPaid())
                .map(TourRecord::getClientName)
                .collect(Collectors.joining("\n- "));

        String message = String.format("Кількість клієнтів: %d\nЗагальна виручка: %.2f\n\nНе оплатили:\n- %s",
                count, totalRevenue, unpaidClients.isEmpty() ? "Всі оплатили!" : unpaidClients);

        showAlert("Аналітика по туру: " + tourName, message);
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
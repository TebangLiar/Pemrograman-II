package com.example.modul07.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import com.example.modul07.model.Book;
import com.example.modul07.model.Customer;
import com.example.modul07.model.Sale;
import com.example.modul07.service.BookService;
import com.example.modul07.service.CustomerService;
import com.example.modul07.service.SaleService;

import java.time.LocalDate;

public class SaleController {
    @FXML private ComboBox<Customer> customerComboBox;
    @FXML private ComboBox<Book> bookComboBox;
    @FXML private TextField quantityField;
    @FXML private DatePicker datePicker;

    @FXML private TableView<Sale> saleTable;
    @FXML private TableColumn<Sale, String> customerColumn;
    @FXML private TableColumn<Sale, String> bookColumn;
    @FXML private TableColumn<Sale, Integer> quantityColumn;
    @FXML private TableColumn<Sale, Double> totalPriceColumn;
    @FXML private TableColumn<Sale, LocalDate> dateColumn;

    private final SaleService saleService = new SaleService();
    private final CustomerService customerService = new CustomerService();
    private final BookService bookService = new BookService();

    @FXML
    public void initialize() {
        customerColumn.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        bookColumn.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        totalPriceColumn.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("saleDate"));

        datePicker.setValue(LocalDate.now());
        refreshData();

        saleTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, selected) -> {
            if (selected != null) {
                quantityField.setText(String.valueOf(selected.getQuantity()));
                datePicker.setValue(selected.getSaleDate());
                selectCustomerById(selected.getCustomerId());
                selectBookById(selected.getBookId());
            }
        });
    }

    public void refreshData() {
        customerComboBox.setItems(customerService.findAllCustomers());
        bookComboBox.setItems(bookService.findAllBooks());
        saleTable.setItems(saleService.findAllSales());
    }

    private void selectCustomerById(int customerId) {
        for (Customer c : customerComboBox.getItems()) {
            if (c.getCustomerId() == customerId) {
                customerComboBox.setValue(c);
                break;
            }
        }
    }

    private void selectBookById(int bookId) {
        for (Book b : bookComboBox.getItems()) {
            if (b.getBookId() == bookId) {
                bookComboBox.setValue(b);
                break;
            }
        }
    }

    private void clearFields() {
        customerComboBox.getSelectionModel().clearSelection();
        bookComboBox.getSelectionModel().clearSelection();
        quantityField.clear();
        datePicker.setValue(LocalDate.now());
        saleTable.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void handleAddSale() {
        try {
            Customer selectedCustomer = customerComboBox.getValue();
            Book selectedBook = bookComboBox.getValue();
            if (selectedCustomer == null || selectedBook == null) {
                showAlert("Validation Error", "Pilih pelanggan dan buku terlebih dahulu.");
                return;
            }
            int qty = Integer.parseInt(quantityField.getText());
            double total = qty * selectedBook.getPrice();

            Sale sale = new Sale(
                    0, qty, total, datePicker.getValue(),
                    selectedCustomer.getCustomerId(), selectedBook.getBookId(),
                    selectedCustomer.getName(), selectedBook.getTitle()
            );
            saleService.addSale(sale);
            refreshData();
            clearFields();
        } catch (NumberFormatException e) {
            showAlert("Input Error", "Jumlah harus berupa bilangan bulat.");
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        }
    }

    @FXML
    private void handleEditSale() {
        Sale selected = saleTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Selection Error", "Please select a sale from the table to edit.");
            return;
        }
        try {
            Customer selectedCustomer = customerComboBox.getValue();
            Book selectedBook = bookComboBox.getValue();
            if (selectedCustomer == null || selectedBook == null) {
                showAlert("Validation Error", "Pilih pelanggan dan buku terlebih dahulu.");
                return;
            }
            int qty = Integer.parseInt(quantityField.getText());
            double total = qty * selectedBook.getPrice();

            selected.setQuantity(qty);
            selected.setTotalPrice(total);
            selected.setSaleDate(datePicker.getValue());
            selected.setCustomerId(selectedCustomer.getCustomerId());
            selected.setBookId(selectedBook.getBookId());

            saleService.updateSale(selected);
            refreshData();
            clearFields();
        } catch (NumberFormatException e) {
            showAlert("Input Error", "Jumlah harus berupa bilangan bulat.");
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        }
    }

    @FXML
    private void handleDeleteSale() {
        Sale selected = saleTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Selection Error", "Please select a sale from the table to delete.");
            return;
        }
        saleService.deleteSale(selected.getSaleId());
        refreshData();
        clearFields();
    }
}
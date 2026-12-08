package com.example.modul07.dao;

import javafx.collections.ObservableList;
import com.example.modul07.model.Sale;

public interface SaleDao {
    void addSale(Sale sale);
    ObservableList<Sale> findAllSales();
    void updateSale(Sale sale);
    void deleteSale(int saleId);
}
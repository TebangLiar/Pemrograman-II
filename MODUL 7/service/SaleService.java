package com.example.modul07.service;

import javafx.collections.ObservableList;
import com.example.modul07.dao.SaleDao;
import com.example.modul07.dao.impl.SaleDaoImpl;
import com.example.modul07.model.Sale;

public class SaleService {
    private final SaleDao saleDao = new SaleDaoImpl();

    public void addSale(Sale sale) {
        validateSale(sale);
        saleDao.addSale(sale);
    }

    public ObservableList<Sale> findAllSales() {
        return saleDao.findAllSales();
    }

    public void updateSale(Sale sale) {
        validateSale(sale);
        saleDao.updateSale(sale);
    }

    public void deleteSale(int saleId) {
        saleDao.deleteSale(saleId);
    }

    private void validateSale(Sale sale) {
        if (sale.getCustomerId() <= 0 || sale.getBookId() <= 0 ||
                sale.getQuantity() <= 0 || sale.getSaleDate() == null) {
            throw new IllegalArgumentException("Please select customer, book, valid quantity, and date.");
        }
    }
}
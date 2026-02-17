package org.example.dao;

import org.example.entity.Product;

import java.util.List;

public interface ProductDao {
    List<Product> findAll();
    void addProduct(Product ph);
    void deleteProductById(int id);
    List<Product> sortByProdNameDesc();
    List<Product> sortByCostDisc();
    List<Product> sortByDiscDesc();
    List<Product> sortByRatingDisc();
    List<Product> filterByName(String name);
    List<Product> filterByBrand(String brand);
    List<Product> filterByCategory(String category);
    List<Product> filterByCostRange(double minCost, double maxCost);

}

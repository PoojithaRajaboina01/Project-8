package service;

import entity.Product;
import java.util.List;

public interface ProductService {

    List<Product> getProductsByCategory(String category);
    List<Product> getProductsByPriceRange(double min, double max);
    List<Product> getProductsSortedByPrice();
    List<Product> getExpensiveProducts(double price);
}
package service;

import entity.Product;
import repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository repo;

    @Override
    public List<Product> getProductsByCategory(String category) {
        return repo.findByCategory(category);
    }

    @Override
    public List<Product> getProductsByPriceRange(double min, double max) {
        return repo.findByPriceBetween(min, max);
    }

    @Override
    public List<Product> getProductsSortedByPrice() {
        return repo.findAllSortedByPrice();
    }

    @Override
    public List<Product> getExpensiveProducts(double price) {
        return repo.findExpensiveProducts(price);
    }
}
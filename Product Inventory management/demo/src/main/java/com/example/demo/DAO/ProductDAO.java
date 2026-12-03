package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Product;
import com.example.demo.Repository.ProductRepository;

@Repository
public class ProductDAO {

    public final ProductRepository repo;

    public ProductDAO(ProductRepository repo) {
        this.repo = repo;
    }

    public Product save(Product product) {
        return repo.save(product);
    }

    public List<Product> getAll() {
        return repo.findAll();
    }

    public Optional<Product> getById(int id) {
        return repo.findById(id);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }

    public List<Product> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public List<Product> getByBrand(String brand) {
        return repo.findByBrand(brand);
    }

    public List<Product> getLowStock(int quantity) {
        return repo.findByQuantityLessThan(quantity);
    }

    public List<Product> getAvailable() {
        return repo.findByAvailabilityTrue();
    }
}
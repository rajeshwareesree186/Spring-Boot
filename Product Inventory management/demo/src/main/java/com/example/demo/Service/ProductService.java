package com.example.demo.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DAO.ProductDAO;
import com.example.demo.Entity.Product;

@Service
public class ProductService {

    public final ProductDAO dao;

    public ProductService(ProductDAO dao) {
        this.dao = dao;
    }

    public Product addProduct(Product product) {

        validateProduct(product);

        updateAvailability(product);

        return dao.save(product);
    }

    public List<Product> getAllProducts() {
        return dao.getAll();
    }

    public Product getProductById(int id) {

        return dao.getById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Product not found"));
    }

    public Product updateProduct(int id, Product product) {

        getProductById(id);

        validateProduct(product);

        product.setId(id);

        updateAvailability(product);

        return dao.save(product);
    }

    public String deleteProduct(int id) {

        getProductById(id);

        dao.delete(id);

        return "Product deleted successfully";
    }

    public List<Product> getByCategory(String category) {
        return dao.getByCategory(category);
    }

    public List<Product> getByBrand(String brand) {
        return dao.getByBrand(brand);
    }

    public List<Product> getLowStock(int quantity) {
        return dao.getLowStock(quantity);
    }

    public List<Product> getAvailable() {
        return dao.getAvailable();
    }

    public void validateProduct(Product product) {

        if (product.getPrice() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Price must be greater than zero");
        }

        if (product.getQuantity() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Quantity cannot be negative");
        }
    }

    public void updateAvailability(Product product) {

        product.setAvailability(product.getQuantity() > 0);
    }
}
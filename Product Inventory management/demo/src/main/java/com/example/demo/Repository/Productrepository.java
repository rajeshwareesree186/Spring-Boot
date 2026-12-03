package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Product;

public interface Productrepository extends JpaRepository<Product, Integer> {

    List<Product> findByCategory(String category);

    List<Product> findByBrand(String brand);

    List<Product> findByQuantityLessThan(int quantity);

    List<Product> findByAvailabilityTrue();

}
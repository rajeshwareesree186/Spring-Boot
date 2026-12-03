
package com.example.demo.DAO;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.demo.Entity.FoodOrder;
import com.example.demo.Repository.FoodOrderRepository;

@Repository
public class FoodOrderDAO {

    private final FoodOrderRepository repository;

    public FoodOrderDAO(FoodOrderRepository repository) {
        this.repository = repository;
    }

    public FoodOrder save(FoodOrder order) {
        return repository.save(order);
    }

    public List<FoodOrder> getAll() {
        return repository.findAll();
    }

    public Optional<FoodOrder> getById(int id) {
        return repository.findById(id);
    }

    public List<FoodOrder> getByCustomer(String name) {
        return repository.findByCustomerName(name);
    }

    public List<FoodOrder> getByStatus(String status) {
        return repository.findByOrderStatus(status);
    }

    public List<FoodOrder> getByDate(LocalDate date) {
        return repository.findByOrderDate(date);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }
}

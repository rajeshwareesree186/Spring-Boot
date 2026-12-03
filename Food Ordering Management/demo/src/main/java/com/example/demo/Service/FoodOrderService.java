
package com.example.demo.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DAO.FoodOrderDAO;
import com.example.demo.Entity.FoodOrder;

@Service
public class FoodOrderService {

    private final FoodOrderDAO dao;

    public FoodOrderService(FoodOrderDAO dao) {
        this.dao = dao;
    }

    public FoodOrder create(FoodOrder order) {

        validateOrder(order);

        order.setTotalAmount(order.getQuantity() * order.getPrice());

        if (order.getOrderStatus() == null ||
            order.getOrderStatus().isBlank()) {
            order.setOrderStatus("PENDING");
        } else {
            validateStatus(order.getOrderStatus());
            order.setOrderStatus(order.getOrderStatus().toUpperCase());
        }

        return dao.save(order);
    }

    public List<FoodOrder> getAll() {
        return dao.getAll();
    }

    public FoodOrder getById(int id) {
        return dao.getById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Order not found"));
    }

    public FoodOrder update(int id, FoodOrder order) {

        FoodOrder oldOrder = getById(id);

        validateOrder(order);
        validateStatus(order.getOrderStatus());

        oldOrder.setCustomerName(order.getCustomerName());
        oldOrder.setPhoneNumber(order.getPhoneNumber());
        oldOrder.setFoodName(order.getFoodName());
        oldOrder.setQuantity(order.getQuantity());
        oldOrder.setPrice(order.getPrice());
        oldOrder.setTotalAmount(order.getQuantity() * order.getPrice());
        oldOrder.setOrderStatus(order.getOrderStatus().toUpperCase());
        oldOrder.setOrderDate(order.getOrderDate());

        return dao.save(oldOrder);
    }

    public void delete(int id) {
        getById(id);
        dao.delete(id);
    }

    public List<FoodOrder> getByCustomer(String name) {
        return dao.getByCustomer(name);
    }

    public List<FoodOrder> getByStatus(String status) {
        validateStatus(status);
        return dao.getByStatus(status.toUpperCase());
    }

    public List<FoodOrder> getByDate(LocalDate date) {
        return dao.getByDate(date);
    }

    private void validateOrder(FoodOrder order) {

        if (order.getQuantity() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Quantity must be positive");
        }

        if (order.getPrice() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Price must be positive");
        }

        if (order.getCustomerName() == null ||
            order.getCustomerName().isBlank() ||
            order.getPhoneNumber() == null ||
            order.getPhoneNumber().isBlank() ||
            order.getFoodName() == null ||
            order.getFoodName().isBlank() ||
            order.getOrderDate() == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Required fields are missing");
        }
    }

    private void validateStatus(String status) {

        if (status == null ||
            !(status.equalsIgnoreCase("PENDING") ||
              status.equalsIgnoreCase("PREPARING") ||
              status.equalsIgnoreCase("DELIVERED") ||
              status.equalsIgnoreCase("CANCELLED"))) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid order status");
        }
    }
}

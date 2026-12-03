
package com.example.demo.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.FoodOrder;
import com.example.demo.Service.FoodOrderService;

@RestController
@RequestMapping("/api/orders")
public class FoodOrderController {

    private final FoodOrderService service;

    public FoodOrderController(FoodOrderService service) {
        this.service = service;
    }

    @PostMapping
    public FoodOrder create(@RequestBody FoodOrder order) {
        return service.create(order);
    }

    @GetMapping
    public List<FoodOrder> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public FoodOrder getById(@PathVariable int id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public FoodOrder update(
            @PathVariable int id,
            @RequestBody FoodOrder order) {
        return service.update(id, order);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Order deleted successfully";
    }

    @GetMapping("/customer/{name}")
    public List<FoodOrder> getByCustomer(
            @PathVariable String name) {
        return service.getByCustomer(name);
    }

    @GetMapping("/status/{status}")
    public List<FoodOrder> getByStatus(
            @PathVariable String status) {
        return service.getByStatus(status);
    }

    @GetMapping("/date/{date}")
    public List<FoodOrder> getByDate(
            @PathVariable LocalDate date) {
        return service.getByDate(date);
    }
}

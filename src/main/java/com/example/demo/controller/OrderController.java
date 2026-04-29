package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.OrderData;
import com.example.demo.repository.OrderRepository;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderRepository repo;

    @GetMapping
    public List<OrderData> getOrders() {
        return repo.findAll();
    }

    @PostMapping
    public OrderData placeOrder(@RequestBody OrderData order) {
        order.setOrderDate(LocalDate.now());
        order.setStatus("Placed");
        return repo.save(order);
    }
}

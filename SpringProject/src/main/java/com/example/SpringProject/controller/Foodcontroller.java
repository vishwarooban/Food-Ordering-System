package com.example.SpringProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.SpringProject.FoodOrder;
import com.example.SpringProject.service.Foodservice;

@RestController
@RequestMapping("/api/foodorders")
public class Foodcontroller {

    @Autowired
    private Foodservice foodService;

    // Create new FoodOrder
    @PostMapping
    public FoodOrder createFoodOrder(@RequestBody FoodOrder foodOrder) {
        return foodService.saveFoodOrder(foodOrder);
    }

    // List all Food Orders
    @GetMapping
    public Iterable<FoodOrder> getAllFoodOrders() {
        return foodService.listAllFoodOrders();
    }

    // Get FoodOrder by ID
    @GetMapping("/{customerId}")
    public FoodOrder getFoodOrderById(@PathVariable Integer customerId) {
        return foodService.getCustomerById(customerId);
    }

    // Update FoodOrder                                                                                          ,,,, 
    @PutMapping("/{customerId}")
    public FoodOrder updateFoodOrder(
            @PathVariable Integer customerId,
            @RequestBody FoodOrder foodOrder) {

        foodOrder.setCustomerId(customerId);
        return foodService.saveFoodOrder(foodOrder);
    }

    // Delete FoodOrder
    @DeleteMapping("/{customerId}")
    public String deleteFoodOrder(@PathVariable Integer customerId) {
        foodService.deleteFoodOrder(customerId);
        return "Food Order Deleted Successfully";
    }
}
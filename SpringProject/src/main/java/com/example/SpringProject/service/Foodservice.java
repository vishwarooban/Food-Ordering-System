package com.example.SpringProject.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SpringProject.FoodOrder;
import com.example.SpringProject.FoodRepository;

@Service
public class Foodservice {

    @Autowired
    private FoodRepository fr;

    // Get all food orders
    public Iterable<FoodOrder> listAllFoodOrders() {
        return fr.findAll();
    }

    // Get food order by customer ID
    public FoodOrder getCustomerById(Integer customerId) {
        return fr.findById(customerId).orElse(null);
    }

    // Save or update a food order
    public FoodOrder saveFoodOrder(FoodOrder foodOrder) {
        return fr.save(foodOrder);
    }

    // Delete food order
    public void deleteFoodOrder(Integer customerId) {
        fr.deleteById(customerId);
    }
}
package com.starbucks.barista_api.service;

import com.starbucks.barista_api.repository.IngredientRepository;
import com.starbucks.barista_api.repository.OrderRepository;
import com.starbucks.barista_api.repository.ProductRepository;
import com.starbucks.barista_api.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private IngredientRepository ingredientRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    public Map<String, Object> getStats() {
        Map<String, Object> stats = new HashMap<>();

        long totalOrders = orderRepository.count();
        long activeOrders = orderRepository.findByStatus("IN_PROGRESS").size();
        long totalProducts = productRepository.count();
        long lowStockAlerts = ingredientRepository.findLowStock().size();
        long activeEmployees = employeeRepository.findByActiveTrue().size();

        double totalSales = orderRepository.findAll()
                .stream()
                .filter(o -> o.getTotal() != null)
                .mapToDouble(o -> o.getTotal())
                .sum();

        stats.put("totalOrders", totalOrders);
        stats.put("activeOrders", activeOrders);
        stats.put("totalProducts", totalProducts);
        stats.put("lowStockAlerts", lowStockAlerts);
        stats.put("activeEmployees", activeEmployees);
        stats.put("totalSales", totalSales);

        return stats;
    }
}
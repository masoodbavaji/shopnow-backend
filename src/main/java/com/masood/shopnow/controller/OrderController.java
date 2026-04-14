package com.masood.shopnow.controller;

import com.masood.shopnow.entity.Order;
import com.masood.shopnow.entity.Product;
import com.masood.shopnow.entity.User;
import com.masood.shopnow.repository.OrderRepository;
import com.masood.shopnow.repository.ProductRepository;
import com.masood.shopnow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    // POST API (CREATE ORDER)
    @PostMapping
    public Order placeOrder(@RequestBody Map<String, Object> data) {

        Long userId = Long.valueOf(data.get("userId").toString());
        Long productId = Long.valueOf(data.get("productId").toString());
        int quantity = Integer.parseInt(data.get("quantity").toString());
        String date = data.get("orderDate").toString();

        User user = userRepository.findById(userId).orElse(null);
        Product product = productRepository.findById(productId).orElse(null);

        Order order = new Order();
        order.setUser(user);
        order.setProduct(product);
        order.setQuantity(quantity);
        order.setOrderDate(LocalDate.parse(date));

        return orderRepository.save(order);
    }

    // GET API (FETCH ORDERS)
    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
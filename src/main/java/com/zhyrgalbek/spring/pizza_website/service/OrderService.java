package com.zhyrgalbek.spring.pizza_website.service;

import java.util.List;
import java.util.Optional;

import com.zhyrgalbek.spring.pizza_website.entity.Order;

public interface OrderService {
    Order save(Order order);
    Order update(Order order);
    Optional<Order> findById(Integer id);
    Optional<Order> findByIdWithItems(Integer id);
    List<Order> findAll();
    void delete(Order order);
    void clearCart(Integer userId);
}

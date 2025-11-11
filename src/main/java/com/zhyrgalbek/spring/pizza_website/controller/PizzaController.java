package com.zhyrgalbek.spring.pizza_website.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.zhyrgalbek.spring.pizza_website.service.PizzaServiceImpl;

@Controller
public class PizzaController {
    private final PizzaServiceImpl pizzaService;

    @Autowired
    public PizzaController(PizzaServiceImpl pizzaService) {
        this.pizzaService = pizzaService;
    }

    // Домашняя страница
    @GetMapping("/pizza")
    public String home(Model model) {
        model.addAttribute("pizzas", pizzaService.findAll());
        return "home";
    }
}

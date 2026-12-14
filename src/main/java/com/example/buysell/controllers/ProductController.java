package com.example.buysell.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // * отвечает за приём всех http запросов; контролирует обращение пользователя к приложению
public class ProductController {
    @GetMapping("/")
    public String products() {
        return "products"; // * "products" -> products.ftlh из папки templates
    }
}

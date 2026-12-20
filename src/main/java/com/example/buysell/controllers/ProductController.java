package com.example.buysell.controllers;

import com.example.buysell.models.Product;
import com.example.buysell.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller // * отвечает за приём всех http запросов; контролирует обращение пользователя к приложению
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService; // * Переменная с модификатором final в Java — это переменная, которой можно присвоить значение только один раз

    @GetMapping("/")
    public String getAllProducts(@RequestParam(name = "title", required = false) String title, Model model) {
        model.addAttribute("products", productService.listProducts(title));

        return "products"; // * "products" -> products.ftlh из папки templates
    }

    @PostMapping("/product/create")
    public String createProduct(Product product) {
        productService.saveProduct(product);

        return "redirect:/"; // * обновление главной страницы
    }

    @GetMapping("/product/{id}")
    public String productInfo(@PathVariable Long id, Model model){
        model.addAttribute("p", productService.getProductById(id));

        return "product_info";
    }

    @PostMapping("/product/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);

        return "redirect:/";
    }
}

package com.example.product.controller;

import com.example.product.model.Product;
import com.example.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {

    @Autowired
    private ProductRepository repository;

    @GetMapping("/")
    public String viewProducts(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "") String category,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        // Fetch paginated results (3 items per page)
        Page<Product> productPage = repository.findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCase(
                keyword, category, PageRequest.of(page, 3));

        // Pass variables to Thymeleaf template
        model.addAttribute("products", productPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("keyword", keyword);
        model.addAttribute("category", category);

        return "products"; // renders templates/products.html
    }
}

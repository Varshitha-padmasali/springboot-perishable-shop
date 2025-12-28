package com.jtspringproject.JtSpringProject.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.jtspringproject.JtSpringProject.models.Product;
import com.jtspringproject.JtSpringProject.services.productService;

@Controller
public class HomeController {

    @Autowired
    private productService productService;

    @GetMapping("/")
    public String home(Model model, Principal principal) {

        // username for navbar
        if (principal != null) {
            model.addAttribute("username", principal.getName());
        }

        // product list for index.jsp
        List<Product> products = productService.getProducts();
        model.addAttribute("products", products);

        return "index"; // maps to /views/index.jsp
    }
}

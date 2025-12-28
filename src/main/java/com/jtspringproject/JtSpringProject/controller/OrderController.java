package com.jtspringproject.JtSpringProject.controller;

import java.util.Map;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.jtspringproject.JtSpringProject.models.Product;

@Controller
public class OrderController {

    @GetMapping("/checkout")
    public String checkout(HttpSession session, Model model) {

    	Map<Product, Integer> cart =
    		    (Map<Product, Integer>) session.getAttribute("cart");


        if (cart == null || cart.isEmpty()) {
            model.addAttribute("msg", "Your cart is empty");
            return "cart";
        }

        int totalItems = 0;
        int totalPrice = 0;

        for (Map.Entry<Product, Integer> entry : cart.entrySet()) {
            totalItems += entry.getValue();
            totalPrice += entry.getKey().getPrice() * entry.getValue();
        }

        model.addAttribute("cart", cart);
        model.addAttribute("totalItems", totalItems);
        model.addAttribute("totalPrice", totalPrice);

        return "orderSummary";
    }
}

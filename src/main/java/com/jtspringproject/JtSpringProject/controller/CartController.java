package com.jtspringproject.JtSpringProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.jtspringproject.JtSpringProject.services.cartService;

@Controller
public class CartController {

    @Autowired
    private cartService cartService;

    @GetMapping("/addToCart")
    public String addToCart(@RequestParam int productId) {
        cartService.addProductToCart(productId);
        return "redirect:/cart";
    }

    @GetMapping("/cart")
    public ModelAndView viewCart() {
        ModelAndView mv = new ModelAndView("cart");
        mv.addObject("cart", cartService.getCart());
        mv.addObject("total", cartService.getTotalPrice());
        return mv;
    }

    @GetMapping("/increase")
    public String increase(@RequestParam int productId) {
        cartService.increaseQuantity(productId);
        return "redirect:/cart";
    }

    @GetMapping("/decrease")
    public String decrease(@RequestParam int productId) {
        cartService.decreaseQuantity(productId);
        return "redirect:/cart";
    }

    @GetMapping("/remove")
    public String remove(@RequestParam int productId) {
        cartService.removeProduct(productId);
        return "redirect:/cart";
    }
}

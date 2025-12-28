package com.jtspringproject.JtSpringProject.services;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jtspringproject.JtSpringProject.dao.productDao;
import com.jtspringproject.JtSpringProject.models.Product;

@Service
public class cartService {

    @Autowired
    private productDao productDao;

    private Map<Product, Integer> cart = new LinkedHashMap<>();

    public void addProductToCart(int productId) {
        Product product = productDao.getProduct(productId);
        if (product == null) return;

        cart.put(product, cart.getOrDefault(product, 0) + 1);
    }

    public void increaseQuantity(int productId) {
        Product product = productDao.getProduct(productId);
        if (cart.containsKey(product)) {
            cart.put(product, cart.get(product) + 1);
        }
    }

    public void decreaseQuantity(int productId) {
        Product product = productDao.getProduct(productId);
        if (cart.containsKey(product) && cart.get(product) > 1) {
            cart.put(product, cart.get(product) - 1);
        }
    }

    public void removeProduct(int productId) {
        Product product = productDao.getProduct(productId);
        cart.remove(product);
    }

    public Map<Product, Integer> getCart() {
        return cart;
    }

    public int getTotalPrice() {
        int total = 0;
        for (Map.Entry<Product, Integer> entry : cart.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }
}

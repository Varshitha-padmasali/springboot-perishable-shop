package com.jtspringproject.JtSpringProject.dao;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.jtspringproject.JtSpringProject.models.CartItem;
import com.jtspringproject.JtSpringProject.models.Product;

@Repository
public class cartDao {

    private List<CartItem> cartItems = new ArrayList<>();

    // ➕ ADD PRODUCT
    public void addProduct(Product product) {
        for (CartItem item : cartItems) {
            if (item.getProduct().getId() == product.getId()) {
                item.increaseQuantity();
                return;
            }
        }
        cartItems.add(new CartItem(product, 1));
    }

    // ➖ DECREASE PRODUCT
    public void decreaseProduct(int productId) {
        Iterator<CartItem> iterator = cartItems.iterator();
        while (iterator.hasNext()) {
            CartItem item = iterator.next();
            if (item.getProduct().getId() == productId) {
                item.decreaseQuantity();
                if (item.getQuantity() == 0) {
                    iterator.remove();
                }
                break;
            }
        }
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }
}

package com.jtspringproject.JtSpringProject.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jtspringproject.JtSpringProject.dao.productDao;
import com.jtspringproject.JtSpringProject.models.Product;

@Service
public class productService {

    @Autowired
    private productDao productDao;

    // ✅ used by HomeController
    public List<Product> getAllProducts() {
        return productDao.getProducts();
    }

    // existing methods (unchanged)
    public List<Product> getProducts() {
        return productDao.getProducts();
    }

    public Product addProduct(Product product) {
        return productDao.addProduct(product);
    }

    public Product getProduct(int id) {
        return productDao.getProduct(id);
    }

    public Product updateProduct(int id, Product product) {
        product.setId(id);
        return productDao.updateProduct(product);
    }

    public boolean deleteProduct(int id) {
        return productDao.deletProduct(id);
    }
}

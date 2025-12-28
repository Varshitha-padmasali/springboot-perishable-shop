package com.jtspringproject.JtSpringProject.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.jtspringproject.JtSpringProject.models.Product;

@Repository
public class productDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Transactional
    public List<Product> getProducts() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Product", Product.class)
                .list();
    }

    @Transactional
    public Product addProduct(Product product) {
        sessionFactory.getCurrentSession().save(product);
        return product;
    }

    @Transactional
    public Product getProduct(int id) {
        return sessionFactory.getCurrentSession()
                .get(Product.class, id);
    }

    @Transactional
    public Product updateProduct(Product product) {
        sessionFactory.getCurrentSession().update(product);
        return product;
    }

    @Transactional
    public Boolean deletProduct(int id) {
        Session session = sessionFactory.getCurrentSession();
        Product product = session.get(Product.class, id);

        if (product != null) {
            session.delete(product);
            return true;
        }
        return false;
    }
}

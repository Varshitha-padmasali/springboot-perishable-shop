package com.jtspringproject.JtSpringProject.dao;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.jtspringproject.JtSpringProject.models.CartProduct;

@Repository
public class cartProductDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Transactional
    public void save(CartProduct cartProduct) {
        sessionFactory.getCurrentSession().save(cartProduct);
    }

    @Transactional
    public void delete(CartProduct cartProduct) {
        sessionFactory.getCurrentSession().delete(cartProduct);
    }
}

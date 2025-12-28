package com.jtspringproject.JtSpringProject.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.jtspringproject.JtSpringProject.models.Category;

@Repository
public class categoryDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Transactional
    public Category addCategory(String name) {
        Category category = new Category();
        category.setName(name);
        sessionFactory.getCurrentSession().saveOrUpdate(category);
        return category;
    }

    @Transactional
    public List<Category> getCategories() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Category", Category.class)
                .list();
    }

    @Transactional
    public Boolean deletCategory(int id) {
        Session session = sessionFactory.getCurrentSession();
        Category category = session.get(Category.class, id);

        if (category != null) {
            session.delete(category);
            return true;
        }
        return false;
    }

    @Transactional
    public Category updateCategory(int id, String name) {
        Category category = sessionFactory.getCurrentSession()
                .get(Category.class, id);
        category.setName(name);
        sessionFactory.getCurrentSession().update(category);
        return category;
    }

    @Transactional
    public Category getCategory(int id) {
        return sessionFactory.getCurrentSession()
                .get(Category.class, id);
    }
}

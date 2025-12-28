package com.jtspringproject.JtSpringProject.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jtspringproject.JtSpringProject.dao.categoryDao;
import com.jtspringproject.JtSpringProject.models.Category;

@Service
public class categoryService {

    @Autowired
    private categoryDao categoryDao;

    public Category addCategory(String name) {
        return categoryDao.addCategory(name);
    }

    public List<Category> getCategories() {
        return categoryDao.getCategories();
    }

    public Boolean deleteCategory(int id) {
        return categoryDao.deletCategory(id);
    }

    public Category updateCategory(int id, String name) {
        return categoryDao.updateCategory(id, name);
    }

    public Category getCategory(int id) {
        return categoryDao.getCategory(id);
    }
}

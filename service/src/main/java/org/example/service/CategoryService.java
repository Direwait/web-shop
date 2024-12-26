package org.example.service;

import org.example.DAO.Impl.CategoryDAOImpl;
import org.example.service.DI.Inject;

public class CategoryService {
    @Inject
    private CategoryDAOImpl categoryDAOImpl;

    public CategoryDAOImpl getCategoryDAOImpl() {
        return categoryDAOImpl;
    }
}

package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.CategoryDAOImpl;

@Getter
public class CategoryService {
    private CategoryDAOImpl categoryDAOImpl;

    public CategoryService (CategoryDAOImpl categoryDAO) {
        this.categoryDAOImpl = categoryDAO;
    }
    public CategoryService() {
    }

    public void getALL(){
        categoryDAOImpl.getAll();
    }
}

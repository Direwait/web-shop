package service;

import DAO.Impl.CategoryDAOImpl;
import DI.Inject;

public class CategoryService {
    @Inject
    private CategoryDAOImpl categoryDAOImpl;

    public CategoryDAOImpl getCategoryDAOImpl() {
        return categoryDAOImpl;
    }
}

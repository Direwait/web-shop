package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.CategoryDAOImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Getter
@Service
public class CategoryService {
    @Autowired
    private CategoryDAOImpl categoryDAOImpl;


    public void getALL(){
        categoryDAOImpl.getAll();
    }
}

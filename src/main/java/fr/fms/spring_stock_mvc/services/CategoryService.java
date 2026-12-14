package fr.fms.spring_stock_mvc.services;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.fms.spring_stock_mvc.dao.CategoryRepository;
import fr.fms.spring_stock_mvc.entities.Category;

@Service
public class CategoryService {
	
	private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    
    public List<Category> getCategories() {
    	return categoryRepository.findAll();
    }
    
    public Category getCategory(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

}

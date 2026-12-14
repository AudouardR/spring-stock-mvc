package fr.fms.spring_stock_mvc.services;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import fr.fms.spring_stock_mvc.entities.Category;

@Component
public class CategoryConverter implements Converter<String, Category> {

    private final CategoryService categoryService;

    public CategoryConverter(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @Override
    public Category convert(String source) {
        if (source == null || source.isBlank()) {
            return null;
        }

        try {
            return categoryService.getCategory(Long.valueOf(source));
        } catch (NumberFormatException e) {
            return null;
        }
    }
    
}
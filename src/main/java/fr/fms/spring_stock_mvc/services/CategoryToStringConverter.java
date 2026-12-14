package fr.fms.spring_stock_mvc.services;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import fr.fms.spring_stock_mvc.entities.Category;

@Component
public class CategoryToStringConverter implements Converter<Category, String> {

    @Override
    public String convert(Category category) {
        return category == null ? "" : String.valueOf(category.getId());
    }
}

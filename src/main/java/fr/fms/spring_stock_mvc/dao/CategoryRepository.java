package fr.fms.spring_stock_mvc.dao;

import fr.fms.spring_stock_mvc.entities.Category;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
	
	List<Category> findByOrderByNameAsc();
	List<Category> findByOrderByNameDesc();
	
}

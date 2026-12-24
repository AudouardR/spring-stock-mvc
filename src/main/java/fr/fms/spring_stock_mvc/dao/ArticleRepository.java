package fr.fms.spring_stock_mvc.dao;

import fr.fms.spring_stock_mvc.entities.Article;
import fr.fms.spring_stock_mvc.entities.Category;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ArticleRepository extends JpaRepository<Article, Long> {
	
	@Query("SELECT SUM(a.price) FROM Article a WHERE a.isInCart = true")
	Double getTotalCartPrice();

    List<Article> findByBrand(String brand);
    List<Article> findByBrandContainsAndNameContains(String brand, String name);
    List<Article> findByBrandContains(String brand);
    List<Article> findByBrandAndPrice(String brand, double price);
    List<Article> findByIsInCart(boolean isInCart);
    Page<Article> findByNameContains(String keyword, Pageable pageable);
    Page<Article> findByCategoryAndNameContains(Category category, String keyword, Pageable pageable);
    Page<Article> findByIsInCart(boolean isInCart, Pageable pageable);
    
}

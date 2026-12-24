
package fr.fms.spring_stock_mvc.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

import fr.fms.spring_stock_mvc.dao.ArticleRepository;
import fr.fms.spring_stock_mvc.entities.Article;
import fr.fms.spring_stock_mvc.entities.Category;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }
    
	public Article findById(Long id) {
		return articleRepository.findById(id).orElse(null);
	}

    public Page<Article> getArticlesByPage(int page, int size) {
        return articleRepository.findAll(PageRequest.of(page, size, Sort.by("id")));
    }
    
    public Page<Article> searchArticles(String keyword, int page, int size) {
    	return articleRepository.findByNameContains(keyword, PageRequest.of(page, size, Sort.by("id")));
    }
    
    public Page<Article> searchArticlesByCategory(Category category, String keyword, int page, int size) {
    	return articleRepository.findByCategoryAndNameContains(category, keyword, PageRequest.of(page, size, Sort.by("id")));
    }

    public Article saveArticle(Article article) {
        return articleRepository.save(article);
    }

    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }
    
    public List<Article> getArticlesFromCart() {
		return articleRepository.findByIsInCart(true);
	}

	public Page<Article> getArticlesFromCart(int page, int size) {
		return articleRepository.findByIsInCart(true, PageRequest.of(page, size, Sort.by("id")));
	}
	
	public double getTotalCartPrice() {
	    Double total = articleRepository.getTotalCartPrice();
	    return total != null ? total : 0.0;
	}
    
}



package fr.fms.spring_stock_mvc.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import fr.fms.spring_stock_mvc.dao.ArticleRepository;
import fr.fms.spring_stock_mvc.entities.Article;
import fr.fms.spring_stock_mvc.entities.Category;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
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
    
    public Article getArticle(Long id) {
        return articleRepository.findById(id).orElse(null);
    }

    public Article saveArticle(Article article) {
        return articleRepository.save(article);
    }

    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }
}

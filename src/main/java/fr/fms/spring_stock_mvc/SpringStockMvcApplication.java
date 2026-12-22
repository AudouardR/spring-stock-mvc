
package fr.fms.spring_stock_mvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

import fr.fms.spring_stock_mvc.entities.Article;
import fr.fms.spring_stock_mvc.entities.Category;
import fr.fms.spring_stock_mvc.dao.ArticleRepository;
import fr.fms.spring_stock_mvc.dao.CategoryRepository;

@SpringBootApplication
public class SpringStockMvcApplication implements CommandLineRunner {

    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    public SpringStockMvcApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringStockMvcApplication.class, args);
    }

    @Override
    public void run(String... args) {
    	Category autres = categoryRepository.save(new Category("Autres"));
    	Category smartphone = categoryRepository.save(new Category("Smartphone"));
    	Category console = categoryRepository.save(new Category("Console"));
    	Category laptop = categoryRepository.save(new Category("Laptop"));

        articleRepository.save(new Article(0, "GalaxyS42", "Samsung", 1000, smartphone));
        articleRepository.save(new Article(0, "iPhone 28,5 Perfect Pro Max Super", "Apple", 1000, smartphone));
        articleRepository.save(new Article(0, "iPhone 17", "Apple", 1200, smartphone));
        articleRepository.save(new Article(0, "R510", "Asus", 2000, laptop));
        articleRepository.save(new Article(0, "MacBook Air", "Apple", 2500, laptop));
        articleRepository.save(new Article(0, "Xbox One", "Microsoft", 400, console));
        articleRepository.save(new Article(0, "Nintendo Switch 2", "Nintendo", 450, console));
        articleRepository.save(new Article(0, "Meta Quest 3S 128 Go", "Meta", 450, autres));
        articleRepository.save(new Article(0, "Samsung S8", "Samsung", 1500, smartphone));
        articleRepository.save(new Article(0, "iPhone 10", "Apple", 500, smartphone));
        articleRepository.save(new Article(0, "PlayStation 5", "Sony", 600, console));
        articleRepository.save(new Article(0, "Xbox 360", "Microsoft", 300, console));

    }
    
}

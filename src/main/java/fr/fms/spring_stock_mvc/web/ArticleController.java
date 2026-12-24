package fr.fms.spring_stock_mvc.web;

import fr.fms.spring_stock_mvc.entities.Article;
import fr.fms.spring_stock_mvc.entities.Category;
import fr.fms.spring_stock_mvc.services.ArticleService;
import fr.fms.spring_stock_mvc.services.CategoryService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ArticleController {
	
	private final ArticleService articleService;
	private final CategoryService categoryService;
	
	public ArticleController(ArticleService articleService, CategoryService categoryService) {
		this.articleService = articleService;
		this.categoryService = categoryService;
	}
	
	@GetMapping("/index")
	public String index(Model model, 
						@RequestParam(name="page", defaultValue = "0")int page,
						@RequestParam(name="keyword", defaultValue = "")String keyword,
						@RequestParam(name="categoryId", defaultValue = "0")long categoryId) {
		Page<Article> articles;
		Category category = categoryService.getCategory(categoryId);
		
		if (category == null) {
			articles = articleService.searchArticles(keyword,page, 5);
		}
		else { 
			articles = articleService.searchArticlesByCategory(category, keyword, page, 5); 
		}
		
		List<Category> categories = categoryService.getCategories();
		
		model.addAttribute("listArticle", articles);
		model.addAttribute("listCategory", categories);
		model.addAttribute("keyword", keyword);
		model.addAttribute("categoryId", categoryId);
		model.addAttribute("svgPathCart", "/icons/cart.svg");
		
		return "articles";
	}
	
	@GetMapping("/cart")
	public String cart(Model model, 
					   @RequestParam(name="page", defaultValue = "0")int page) {
		
		Page<Article> cart = articleService.getArticlesFromCart(page, 5);
		
		model.addAttribute("myCart", cart);
		model.addAttribute("totalPrice", articleService.getTotalCartPrice());
		
		return "cart";
	}
	
	@PostMapping("/delete")
	public String deleteArticle(@RequestParam("id") Long id,
								@RequestParam(name="page", defaultValue = "0")int page,
								@RequestParam(name="keyword", defaultValue = "")String keyword,
								RedirectAttributes redirectAttributes) {

		if (articleService.findById(id) != null) {
			articleService.deleteArticle(id);
			
			if (articleService.findById(id) == null) {
				redirectAttributes.addFlashAttribute(
		        	"sauvegarde",
		        	"Article supprimé !"
		        );
			}
		}
		
		redirectAttributes.addAttribute("page", page);
		redirectAttributes.addAttribute("keyword", keyword);
		
		return "redirect:/index";
	}
	
	@PostMapping("/add")
	public String addToCart(@RequestParam("id") Long id,
							@RequestParam(name="page", defaultValue = "0")int page,
							@RequestParam(name="keyword", defaultValue = "")String keyword,
							RedirectAttributes redirectAttributes) {
		Article article = articleService.findById(id);
		
		if (article != null) {
            article.setInCart(true);
            articleService.saveArticle(article);
            
            if (article.isInCart()) {
	            redirectAttributes.addFlashAttribute(
	        	    "sauvegarde",
	        	    "Article " + article.getName() + " ajouté au panier !"
	        	);
            }
        }
		
		redirectAttributes.addAttribute("page", page);
		redirectAttributes.addAttribute("keyword", keyword);
		return "redirect:/index";
	}
	
	@PostMapping("/remove")
	public String removeFromCart(@RequestParam("id") Long id,
							@RequestParam(name="page", defaultValue = "0")int page,
							@RequestParam(name="route", defaultValue = "index")String route,
							@RequestParam(name="keyword", defaultValue = "")String keyword,
							RedirectAttributes redirectAttributes) {
		Article article = articleService.findById(id);
		
		if (article != null) {
            article.setInCart(false);
            articleService.saveArticle(article);
            
            if (!article.isInCart()) {
	            redirectAttributes.addFlashAttribute(
	        	    "sauvegarde",
	        	    "Article " + article.getName() + " retiré du panier !"
	        	);
            }
        }
		
		redirectAttributes.addAttribute("page", page);
		if (route.equals("index")) {
			redirectAttributes.addAttribute("keyword", keyword);
		}
		return "redirect:/" + route;
	}
	
	@GetMapping("/article")
	public String article(Model model,
						  @RequestParam(name="id", required = false) Long id) {
		
		Article article;
		if (id == null) {
			article = new Article();
		}
		else {
			article = articleService.findById(id);
			
			if (article == null) {
				return "redirect:/index";
			}
		}
		
		model.addAttribute("article", article);
		model.addAttribute("listCategory", categoryService.getCategories());
		return "article";
	}
	
	@PostMapping("/save")
	public String saveArticle(
	        @ModelAttribute("article") @Valid Article article,
	        BindingResult bindingResult,
	        RedirectAttributes redirectAttributes,
	        Model model) {

	    if (bindingResult.hasErrors()) {
	        model.addAttribute("listCategory", categoryService.getCategories());
	        return "article";
	    }
	    
	    if (article.getId() != 0) {
	        Article existingArticle =
	                articleService.findById(article.getId());

	        if (existingArticle != null) {
	            article.setInCart(existingArticle.isInCart());
	        }
	    }

	    articleService.saveArticle(article);
	    
	    redirectAttributes.addFlashAttribute(
		        "sauvegarde",
		        "Article " + article.getName() + " sauvegardé !"
		    );

	    return "redirect:/index";
	}
}

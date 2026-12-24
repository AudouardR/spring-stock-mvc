package fr.fms.spring_stock_mvc.entities;

import java.util.Collection;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Category : Catégorie d'article
 * 
 * id : Identifiant de la catégorie
 * name : Nom de la catégorie
 * tasks : Liste des articles de cette catégorie
 */
@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = "articles")
public class Category {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@NotBlank(message = "Le nom est obligatoire")
	@Size(min = 1, max = 100, message = "Le nom doit contenir entre 1 et 100 caractères")
	private String name;
	
	@OneToMany(mappedBy = "category")
	private Collection<Article> articles;
	
	public Category(String name) {
		this.name = name;
	}

}

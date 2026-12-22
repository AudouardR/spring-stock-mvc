package fr.fms.spring_stock_mvc.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Article {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@NotBlank(message = "Le nom est obligatoire")
	@Size(min = 1, max = 100, message = "Le nom doit contenir entre 1 et 100 caractères")
	private String name;
	
	@NotBlank(message = "La marque est obligatoire")
	@Size(min = 1, max = 100, message = "La marque doit contenir entre 1 et 100 caractères")
	private String brand;
	
	@DecimalMin(value = "0.0", message = "Le prix doit être supérieur ou égal à 0")
	private double price;
	
	@ManyToOne @JoinColumn(name = "category_id")
	@NotNull(message = "Veuillez sélectionner une catégorie")
	private Category category;
	
	//public Article() {} 
	
	/*
	public Article(String name, String brand, double price, Category category) {
		this.name = name;
		this.brand = brand;
		this.price = price;
		this.category = category;
	}
	
	public long getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public String getBrand() {
		return brand;
	}
	
	public double getPrice() {
		return price;
	}
	
	public Category getCategory() {
		return category;
	}
	
	public void setId(long id) {
		this.id = id;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}
	
	public void setCategory(Category category) {
		this.category = category;
	}
	
	@Override
	public String toString() {
		return "[Article numéro " + id + "; " + name + "; " + brand + "; " + price + "€; " + category.getName() + "]";
	}
	*/
}

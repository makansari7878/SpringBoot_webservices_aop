package com.example.ansari.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.ansari.model.Product;
import com.example.ansari.service.ProductService;

@RestController
public class ProductContorller {
	
	@Autowired
	ProductService productService;
	
	@RequestMapping("/products")
	public List<Product> getProducts() {
		return productService.getProducts();
	}
	
	@RequestMapping("/products/{prodId}")
	public Optional<Product> getProductById(@PathVariable("prodId") int prodId) {
		return productService.getProductById(prodId);
	}
	
	@PostMapping("/setproducts")
	public void addProduct(@RequestBody Product  prod) {
		productService.addProduct(prod);
	}
	
	
	
	
	
	
	

}

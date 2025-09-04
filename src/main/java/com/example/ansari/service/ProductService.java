package com.example.ansari.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.Marker;
import org.slf4j.MarkerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ansari.exceptions.ProductNotFoundException;
import com.example.ansari.model.Product;

@Service
public class ProductService {	
	private static final Logger logger = LoggerFactory.getLogger(ProductService.class);

	
	List<Product> products = new ArrayList<>(Arrays.asList(
			new Product(101, "laptop", 600),
			new Product(102, "desktop", 500),
			new Product(103, "mobile", 400)			
			));
	
	public List<Product> getProducts() {
		return products;
	}
	
	/*
	 * public Product getProductById(int prodId) { Marker marker =
	 * MarkerFactory.getMarker("enc"); logger.info(marker, "TESTING LOGS FOR PROD");
	 * 
	 * return products.stream() .filter(prd -> prd.prodId() == prodId) .findAny()
	 * .orElseThrow(() -> new ProductNotFoundException ("Product with ID " + prodId
	 * + " not found.")); }
	 */
	
	public Optional<Product> getProductById(int prodId) {   
		
		int[] array = new int[3];
		var res = array[4];

	    return products.stream()
	            .filter(prd -> prd.prodId() == prodId)
	            .findFirst();
	}
	public void addProduct(Product  prod) {
		products.add(prod);
	}
	
	
	

}



























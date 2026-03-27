package com.ecommerce.productservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.productservice.domain.Product;
import com.ecommerce.productservice.repository.ProductRepo;

@Service
public class ProductService {

	@Autowired
	private ProductRepo productRepo;
	
	public Product createProduct(Product product) {
		return productRepo.save(product);
	}

	public List<Product> getAllProducts() {
		return productRepo.findAll();
	}
	
	public Product getById(Long id) {
		return productRepo.findById(id).orElseThrow(()->
								new RuntimeException("Product not found for id: " + id));
	}
	
	public Product updateProduct(Long id, Product updatedProduct) {
	    Product existing = productRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Product not found"));

	    if (updatedProduct.getName() != null) {
	        existing.setName(updatedProduct.getName());
	    }
	    if (updatedProduct.getDescription() != null) {
	        existing.setDescription(updatedProduct.getDescription());
	    }
	    if (updatedProduct.getPrice() != null) {
	        existing.setPrice(updatedProduct.getPrice());
	    }
	    if (updatedProduct.getStock() != null) {
	        existing.setStock(updatedProduct.getStock());
	    }
	    if (updatedProduct.getCategory() != null) {
	        existing.setCategory(updatedProduct.getCategory());
	    }

	    return productRepo.save(existing);
	}
	
	public void deleteProduct(Long id) {
	    Product product = productRepo.findById(id).orElseThrow(() -> 
	    						new RuntimeException("Product not found for id: " + id));
	    productRepo.delete(product);
	}
	
}

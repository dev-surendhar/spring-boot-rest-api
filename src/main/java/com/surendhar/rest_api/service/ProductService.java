package com.surendhar.rest_api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.surendhar.rest_api.entity.Product;
import com.surendhar.rest_api.repository.ProductRepository;

@Service
public class ProductService {

	private ProductRepository productRepository;
	
	@Autowired
	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}
	
	public Product createProducts(Product product) {
		return productRepository.save(product);
	}
	
	public List<Product> createBulkProducts(List<Product> products){
		return productRepository.saveAll(products);
	}
	
	public List<Product> getAllProducts() {
		return productRepository.findAll();
	}
	
	public Optional<Product> getProductById(Long id){
		return productRepository.findById(id);
	}
	
	public Product updateProduct(Long id, Product product) {
		Optional<Product> existProd = productRepository.findById(id);
		if(existProd.isPresent()) {
			Product prod = existProd.get();
//			prod.setId(product.getId());
			prod.setName(product.getName());
			prod.setPrice(product.getPrice());
			prod.setQuantity(product.getQuantity());
			return productRepository.save(prod);
		}
		else {
			throw new RuntimeException("Product not found");
		}
	}
	
	public void deleteProduct(Long id) {
		Optional<Product> prod = productRepository.findById(id);
		if(prod.isPresent()) {
			Product p = prod.get();
			productRepository.delete(p);
		}
		else {
			throw new RuntimeException("Product not found");
		}
		
	}
	
	public List<Product> searchByName(String keyword){
		return productRepository.findByNameContaining(keyword);
	}
}

package com.surendhar.rest_api.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.surendhar.rest_api.entity.Product;
import com.surendhar.rest_api.service.ProductService;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
public class ProductController {

	private ProductService productService;
	
	@Autowired
	public ProductController(ProductService productService) {
		this.productService = productService;
	}
	
	@PostMapping("/create")
	public ResponseEntity<Product> createProducts(@RequestBody Product product) {
		Product newprod = productService.createProducts(product);
		return ResponseEntity.ok(newprod);
	}
	
	@PostMapping("/create/bulk")
	public ResponseEntity<List<Product>> createBulkProducts(@RequestBody List<Product> products) {
		List<Product> prod = productService.createBulkProducts(products);
		return ResponseEntity.ok(prod);
	}
	
	@GetMapping("/get")
	public List<Product> getAllProducts(){
		return productService.getAllProducts();
	}
	
	@GetMapping("/get/{id}")
	public Optional<Product> getProductById(@PathVariable Long id){
		Optional<Product> prod = productService.getProductById(id);
		if(prod.isPresent()) {
			return prod;
		}
		else {
			throw new RuntimeException("Product not found with id: " + id);
		}
		
//        return product.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());		
	}
	
	@PutMapping("put/{id}")
	public ResponseEntity<Product> updateProductById(@PathVariable Long id,@RequestBody Product product) {
		Product prod = productService.updateProduct(id, product);
		return ResponseEntity.ok(prod);
	}
	
	@DeleteMapping("del/{id}")
	public ResponseEntity<String> deleteProductById(@PathVariable Long id){
		productService.deleteProduct(id);
		return ResponseEntity.ok("Product with ID " + id + " was successfully deleted.");
	}
	
	@GetMapping("search/{keyword}")
	public List<Product> searchByName(@PathVariable String keyword){
		return productService.searchByName(keyword);
	}
}

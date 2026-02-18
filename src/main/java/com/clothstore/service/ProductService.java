package com.clothstore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.clothstore.model.Product;
import com.clothstore.repository.ProductRepository;

@Service
public class ProductService {
	
	    @Autowired private ProductRepository productRepo;

	    public List<Product> getAllProducts() {
	        return productRepo.findAll();
	    }

	    public Product addProduct(Product product) {
	        return productRepo.save(product);
	    }
	


}

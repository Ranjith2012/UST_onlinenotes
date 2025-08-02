package com.example.SpringBootAPP.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringBootAPP.model.Products;
import com.example.SpringBootAPP.service.ProductsService;

@RestController
public class ProductController {
	
	@Autowired
	ProductsService service;
	
	@GetMapping("/products")
	public List<Products> get_product(){
		return service.getproduct();
		}
	
	@GetMapping("/products/{prodID}")
	public Products getproductID(@PathVariable int prodID) {
		return service.getproduct_ID(prodID);
	}
	
	@PostMapping("")
	public void addprod() {
		
	}
	
}

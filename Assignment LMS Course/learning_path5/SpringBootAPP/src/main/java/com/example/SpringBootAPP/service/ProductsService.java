package com.example.SpringBootAPP.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.SpringBootAPP.model.Products;

@Service
public class ProductsService {
	
	List<Products> product = Arrays.asList(new Products(101,"Laptop",50000),
			new Products(102, "Mobile", 40000),
			new Products(103, "Headset", 300)
			);
	
	public List<Products> getproduct(){
		return product;
	}
	
	public Products getproduct_ID(int prodID) {
		return product.stream().filter(p -> p.getProd_Id()==prodID).findFirst().get();
	}
	
	public void addproduct(Products prod) {
		product.add(prod);
	}
}

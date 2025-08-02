package com.example.SpringBootAPP.model;

public class Products {
	private int prod_Id;
	private String prod_name;
	private int prod_price;
	
	public Products(int prod_Id, String prod_name, int prod_price) {
		super();
		this.prod_Id = prod_Id;
		this.prod_name = prod_name;
		this.prod_price = prod_price;
	}

	
	
	public Products() {
		// TODO Auto-generated constructor stub
	}



	public int getProd_Id() {
		return prod_Id;
	}

	public void setProd_Id(int prod_Id) {
		this.prod_Id = prod_Id;
	}

	public String getProd_name() {
		return prod_name;
	}

	public void setProd_name(String prod_name) {
		this.prod_name = prod_name;
	}

	public int getProd_price() {
		return prod_price;
	}

	public void setProd_price(int prod_price) {
		this.prod_price = prod_price;
	}
	
	
	
}

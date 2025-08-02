package com.MultipleDataproviders;

import org.testng.annotations.Test;

public class Searchmember {
	
	@Test(dataProvider = "Enter Login")
	public void test3(String user) {
		System.out.println("Search member in database :" +user);
		
	}
}

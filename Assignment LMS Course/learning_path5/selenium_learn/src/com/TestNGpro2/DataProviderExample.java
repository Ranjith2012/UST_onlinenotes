package com.TestNGpro2;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderExample {
	
	@Test(dataProvider = "fetchdata")
	public void test1(String name) {
		System.out.println(name);
	}
	
	@DataProvider(name ="fetchdata")
	public String[] arr() {
		return new String[] {"Ranjith Kumar","Karthik","Mani"};
	}

}

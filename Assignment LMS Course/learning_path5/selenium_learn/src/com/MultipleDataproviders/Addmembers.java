package com.MultipleDataproviders;

import org.testng.annotations.Test;

public class Addmembers {
	@Test(dataProvider = "Add member")
	public void test1(String user) {
		System.out.println("Add the member in copration : "+user);
	}
}

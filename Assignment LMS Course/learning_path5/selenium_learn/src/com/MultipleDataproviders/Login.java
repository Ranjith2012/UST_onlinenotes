package com.MultipleDataproviders;


import org.testng.annotations.DataProvider;
import org.testng.annotations.Guice;
import org.testng.annotations.Test;
 // <!-- Adding external jar to run this program-->
public class Login {
	
	@Test(dataProvider = "EnterLogin" )
	public void test1(String user) {
		System.out.println("Login Sccessfully : "+user);
	}
	
}

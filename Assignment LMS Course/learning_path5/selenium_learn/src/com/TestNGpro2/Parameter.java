package com.TestNGpro2;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


//------------------Run only in Xml file  -------------------


public class Parameter {
	@Parameters({"Price money"})  //<!-- Passsing the price value in Xml file parameter.xml-->
	@Test
	public void test1(int price) {
		System.out.println("The wining Price Amount is :"+price);
	}
	
	@Parameters({"Price money","Brand of product","Country of product"})  
	@Test
	public void test2(int price,String Brand,String Country) {
		System.out.println("The wining Price Amount is :"+price);
		System.out.println("The Brand nameis  :"+Brand);
		System.out.println("The since in :"+Country);
	}
}

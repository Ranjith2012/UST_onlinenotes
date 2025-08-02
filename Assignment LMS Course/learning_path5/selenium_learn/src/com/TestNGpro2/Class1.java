package com.TestNGpro2;

import java.util.List;

import org.testng.TestNG;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.collections.Lists;

public class Class1 {
	
//	public static void main(String []args) {
//		
//		TestNG test= new TestNG();
//		List<String> list = Lists.newArrayList();
//		list.add("./testng.xml");
//		test.setTestSuites(list);
//		test.run();
//	}
	
	
	@BeforeTest
	public void beforetest() {
		System.out.println("Before test");
	}
	
	@BeforeMethod
	public void before() {
		System.out.println("Before method");
	}
	
	@BeforeSuite
	public void beforesuite() {
		System.out.println("Before suite");
	}
	
	@AfterSuite
	public void Aftersuite() {
		System.out.println("After suite");
	}
	
	@AfterMethod
	public void after2() {
		System.out.println("After method");
	}
	
	@AfterTest
	public void after1() {
		System.out.println("After Test");
	}
	
	
	@BeforeClass
	public void test6() {
		System.out.println(" Before Class ");
		
	}
	@AfterClass
	public void test7() {
		System.out.println(" After Class ");
		
	}
	
}

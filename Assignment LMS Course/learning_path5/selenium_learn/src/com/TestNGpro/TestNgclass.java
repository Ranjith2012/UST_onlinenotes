package com.TestNGpro;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNgclass {
	int [] arr;
	int n=2;
	
	@BeforeSuite
	public void test_suite() {
		System.out.println("Before suite");
	}
	@BeforeMethod
	public void test_Btest() {
		for(int i=0;i<arr.length;i++) {
			arr[i]=n*i;
		}
	}
	@BeforeTest
	public void test_atest() {
		arr = new int [5];
	}
	
	@Test
	public void test1() {
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}
	
	@Test
	public void test2() {
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}
	
	@AfterMethod
	public void test_Atest() {
		for(int i=0;i<arr.length;i++) {
			arr[i]=0;
		}
		n+=2;
	}
	@AfterTest
	public void test_mtest() {
		for(int i=0;i<arr.length;i++) {
			arr[i]=1;
		}
	}
	
	@AfterSuite
	public void test_Asuite() {
		System.out.println("After suite");
	}
	
}

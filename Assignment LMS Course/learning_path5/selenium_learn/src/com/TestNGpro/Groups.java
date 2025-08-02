package com.TestNGpro;

import org.testng.annotations.Test;

public class Groups {
	@Test(groups = {"Fist1to5"})
	public void test1() {
		System.out.println("Test1 Run");
	}
	
	@Test(groups = {"Fist1to5"})
	public void test2() {
		System.out.println("Test2 Run");
	}
	
	@Test(groups = {"Fist1to5"})
	public void test3() {
		System.out.println("Test3 Run");
	}
	
	@Test(groups = {"Fist1to5"})
	public void test4() {
		System.out.println("Test4 Run");
	}
	@Test(groups = {"Fist1to5"})
	public void test5() {
		System.out.println("Test5 Run");
	}
	@Test(groups = {"Next6to10"})
	public void test6() {
		System.out.println("Test6 Run");
	}
	@Test(groups = {"Next6to10"})
	public void test7() {
		System.out.println("Test7 Run");
	}
	@Test(groups = {"Next6to10"})
	public void test8() {
		System.out.println("Test8 Run");
	}
	@Test(groups = {"Next6to10"})
	public void test9() {
		System.out.println("Test9 Run");
	}
	@Test(priority = 5,groups = {"Next6to10"})
	public void test10() {
		System.out.println("Test10 Run");
	}
	

}

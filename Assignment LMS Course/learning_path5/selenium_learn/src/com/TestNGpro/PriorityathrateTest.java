package com.TestNGpro;

import org.testng.annotations.Test;

public class PriorityathrateTest {
	
	@Test(priority = 5)
	public void test5() {
		System.out.println("Test5 Run");
	}
	
	@Test(priority = 2)
	public void test2() {
		System.out.println("Test2 Run");
	}
	
	@Test(priority = 3)
	public void test3() {
		System.out.println("Test3 Run");
	}
	
	@Test(priority = 4)
	public void test4() {
		System.out.println("Test4 Run");
	}
	
	@Test(timeOut = 5000)
	public void test1() {
		System.out.println("Test1 Run");
	}

}

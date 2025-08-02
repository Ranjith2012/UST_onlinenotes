package com.TestNGpro2;

import org.testng.annotations.Test;

public class EnabledclassANDMethod extends Class1{
	@Test(enabled = false)//This test case not run
	public void test1() {
		System.out.println(" test 1 Run ");
		
	}
	@Test
	public void test2() {
		System.out.println(" test 2 Run ");
		
	}
	
}

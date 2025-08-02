package com.Mynew;

import static org.mockito.Mockito.mock;

import org.junit.BeforeClass;
import org.junit.Test;

public class MyclassTest {
	
	private MyclassInterface inter;
	private Myclass cls;
	
	@BeforeClass
	public void setup() {
		inter = mock(MyclasssInterface.class);
	}
	
	@Test
	public void test1() {
		
	}
}

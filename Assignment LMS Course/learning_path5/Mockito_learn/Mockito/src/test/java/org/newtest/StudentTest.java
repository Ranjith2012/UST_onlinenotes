package org.newtest;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.Before;
import org.junit.jupiter.api.Test;

class StudentTest {
	
	@Before
	public void method() {
	}
	
	
	@Test
	void test() {
		studentInterface service = mock(studentInterface.class);
		Studentfile f = new Studentfile(service);
		when(service.name_interface("Dummy")).thenReturn("Ranjith Kumar");
		
		assertEquals("Ranjith Kumar",f.name_ret("Dummy"));
	}
	
	@Test
	void test2() {
		studentInterface service = mock(studentInterface.class);
		Studentfile f = new Studentfile(service);
		when(service.name_interface("Dummy")).thenReturn("Kumar");
		
		assertEquals("Kumar",f.name_ret("Dummy"));
	}

}
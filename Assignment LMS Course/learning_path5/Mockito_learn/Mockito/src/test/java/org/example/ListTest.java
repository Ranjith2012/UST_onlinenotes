package org.example;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;


public class ListTest {

	  @Test
		public void test3() {
			List l = mock(List.class);
			when(l.size()).thenReturn(2);
			assertEquals(2,l.size());
		}
	  
	  @Test
		public void test_return() {
			List l = mock(List.class);
			when(l.size()).thenReturn(2).thenReturn(3);
			assertEquals(2,l.size());
			assertEquals(3,l.size());
		}
	  
	  @Test
		public void test_argumentmatcher() {
			List l = mock(List.class);
			
			//argumentmatcher
			when(l.get(0)).thenReturn("Hi da");
			assertEquals("Hi da",l.get(0));
		}
	  
	  @Test
		public void Exception_throws() {
			List l = mock(List.class);
			when(l.get(anyInt())).thenThrow(new RuntimeException("something"));
			assertThrows(RuntimeException.class, () -> l.get(0));
		}
	  
	
}

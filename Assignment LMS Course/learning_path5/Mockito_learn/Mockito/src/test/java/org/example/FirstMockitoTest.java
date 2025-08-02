package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;

class FirstMockitoTest {
	
	TodoInterface inter_face = mock(TodoInterface.class);
    Todoclass n = new Todoclass(inter_face);
    
    @Test
    public void test1(){
        when(inter_face.retrive(5,5)).thenReturn(10);
        assertEquals(10,n.retrieveTodosRelatedToSpring(5,5));
        System.out.println("Executed 1");
    }
    
    @Test
    public void test2(){
        when(inter_face.retrive(5,7)).thenReturn(12);
        assertEquals(12,n.retrieveTodosRelatedToSpring(5,7));
        System.out.println("Executed 2");
    }
    
   
    

}
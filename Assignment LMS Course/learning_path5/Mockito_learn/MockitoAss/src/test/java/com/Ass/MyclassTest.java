package com.Ass;

import static org.junit.Assert.assertEquals;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import org.junit.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MyclassTest {
	
	private int[] array1;
	private int[] array2;
	private int[] sortedArray;
	
	
	public static Arraysort arr;
	
	@BeforeClass
	public static void setup1() {
		 arr = new Arraysort();
	}
	
	
	@Before
    public void setUp() {
        array1 = new int[] { 5, 3, 8, 2, 4 };
        array2 = new int[] { 2, 3, 4, 5, 8 };
        sortedArray = new int[] { 2, 3, 4, 5, 8 };
    }

    @After
    public void tearDown() {
        System.out.println("Cleaning up after each test...");
        array1 = null;
        array2 = null;
        sortedArray = null;
    }
	
    @Test
	public void array_sorting() {
		int [] res = arr.sortArray(array1);
		assertArrayEquals(sortedArray,res);
	}

}

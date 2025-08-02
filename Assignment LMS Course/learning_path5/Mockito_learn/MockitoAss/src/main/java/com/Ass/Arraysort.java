package com.Ass;

import java.util.Arrays;

public class Arraysort {
		
	public int[] sortArray(int[] array) {
        Arrays.sort(array);
        return array;
    }
    
    public boolean isArrayEqual(int[] array1, int[] array2) {
        return Arrays.equals(array1, array2);
    }

}

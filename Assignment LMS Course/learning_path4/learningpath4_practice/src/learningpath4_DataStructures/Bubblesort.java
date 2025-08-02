package com.learningpath4_DataStructures;

public class Bubblesort {
    public static void main(String[] args) {
        int[] nums={2,9,7,6,8};
        int temp=0;
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length-i-1;j++){
                if(nums[j]>nums[j+1]){
                    temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }
        }

        System.out.println("sorted Array");
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i]+" ");
        }

    }
}

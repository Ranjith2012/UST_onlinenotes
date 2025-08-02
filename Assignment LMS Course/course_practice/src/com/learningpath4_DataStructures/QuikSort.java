package com.learningpath4_DataStructures;

public class QuikSort {

    public static void quiksorting(int[] arr, int low , int high){
        if(low<high){
            int pi = partition(arr, low, high);
            quiksorting(arr,low,pi-1);
            quiksorting(arr,pi+1,high);
        }
    }

    public static int partition(int[] arr , int low, int high){
        int pivot = arr[high];
        int i=low-1;

        for(int j=low;j<high;j++){
            if(arr[j]<pivot){
                i++;
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        int temp= arr[i+1];
        arr[i+1]=arr[high];
        arr[high]=temp;

        return i+1;
    }

    public static void main(String[] args) {
        int[] arr = {2,8,3,9,7,1};

        quiksorting(arr, 0, arr.length-1);


        for(int n :arr){
            System.out.print(n+" ");
        }
    }
}

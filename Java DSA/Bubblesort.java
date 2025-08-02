/**
 * Bubblesort
 */
public class Bubblesort {
    public static void main(String[] args) {
        int [] nums = {2,3,4,1,10,5,6};
        int size = nums.length;
        int temp=0;

        for(int i=0;i<size;i++){
            for(int j=0;j<size-i-1;j++){  //size-i-1 represent after sorting one element that reduse the size
                if(nums[j]>nums[j+1]){
                    temp = nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                }
            }
        }

        for (int n : nums) {
            System.out.print(n+" ");
        }
    }
}
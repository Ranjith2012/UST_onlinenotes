public class Selectionsort {
    public static void main(String[] args) {
        int[] nums = {8,9,1,5,2,4};
        int size = nums.length;
        int minimum=-1;
        int temp=0;

        for(int i=0;i<size;i++){
            minimum = i;
            for(int j=i+1;j<size;j++){
                if(nums[minimum]>nums[j]){
                    minimum=j;
                }
            }
            temp = nums[minimum];
            nums[minimum]= nums[i];
            nums[i]=temp; 
        }

        for (int n : nums) {
            System.out.print(n+" ");
        }
    }
    
}

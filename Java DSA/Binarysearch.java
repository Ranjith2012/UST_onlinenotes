class Binarysearch {
    public static void main(String[] args) {
        int [] nums={1,2,3,4,5};
        int t=2;

        int result =binarysearch(nums, t);
        System.out.println(nums[result]);      
    }    


    public static int binarysearch(int[] nums , int t){

        int l=0,r=nums.length-1;
        while(l<=r){
            int mid=(r+l)/2;
            if (nums[mid]==t){
                return mid;
            }
            else if(t>nums[mid]){
                l=mid+1;
            }
            else{
                r= mid-1;
            }
        }
        return -1;
    }
}
 
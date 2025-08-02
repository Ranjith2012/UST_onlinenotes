import java.util.*;
public class Linearsearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number of elements");
        int n = sc.nextInt();

        int[] nums= new int[n];
        System.out.println("Enter the elements");
        for (int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }

        System.out.println("enter target value");
        int t = sc.nextInt();
        int result = linear_search(nums, t);
        System.out.println(nums[result]);

        sc.close();
    }
    public static int linear_search(int[] nums,int t){
        for (int i=0;i<nums.length;i++){
            if (nums[i]==t){
                return i;
            }
        }
        return -1;
    }
}

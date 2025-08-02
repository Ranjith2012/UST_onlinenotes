import java.util.ArrayList;

public class problem4 {
    public static void main(String[] args) {

        /*
         * 17. Java Array Program For Array Rotation
            Input: arr[] = {1, 2, 3, 4, 5, 6, 7},  d = 2
            Output:  3 4 5 6 7 1 2

            Explaination: d=2 so 2 elements are rotated to the end of the array. So, 1 2 is rotated back
            So, Final result: 3, 4, 5, 6, 7, 1, 2
         */

        int n[]={1,2,3,4,5,6,7,8,9};
 	   int ind=3;
 	   int s=n.length;
 	   ArrayList<Integer> g = new ArrayList<>();
 	   for(int i=ind;i<s;i++){
 	       g.add(n[i]);
 	   }
 	   for(int i=0;i<ind;i++){
 	       g.add(n[i]);
 	   }
 	   System.out.println(g);
    }
    
}

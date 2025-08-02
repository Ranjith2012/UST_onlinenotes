public class problam1{
    public static void main(String[] args) {
		
        /*Java Program to Find Sum of Fibonacci Series Numbers of First N Even Indexes
         * 
         * Input: n = 4
            Output: 33
            N = 4, So here the fibonacci series will be produced from 0th term till 8th term:
            0, 1, 1, 2, 3, 5, 8, 13, 21
            Sum of numbers at even indexes = 0 + 1 + 3 + 8 + 21 = 33.

            Input: n = 7
            Output: 609
            0 + 1 + 3 + 8 + 21 + 55 + 144 + 377 = 609.
         * 
         */
        
        int n = 4;
		int s = n*2;
		int[] arr = new int [s];
		
		
		
		int n1 = 0,n2=1,n3;
		int j=1;
		for(int i=2;i<=s;i++){
		    n3=n1+n2;
		    if (i%2==0){
		        arr[j]=n3;
		        j++;
		    }
		    n1=n2;
		    n2=n3;
		}
		
		
		int sum=0;
		for (int i=0;i<=n;i++){
			System.out.println(arr[i]);
		    sum = sum+arr[i];
		}
		System.out.println(sum);
	}
}
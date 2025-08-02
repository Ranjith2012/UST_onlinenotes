import java.util.Scanner;

public class problem3 {
    public static void main(String[] args) {
        
        /*
         * 16. Write Java Program to Find the Tranpose of Matrix
            Input: 
            [ [ 1, 2, 3 ]
            [ 4, 5, 6 ]
            [ 7, 8, 9 ] ]
            Output: 
            [ [ 1, 4, 7]
            [ 2, 5, 8]
            [ 3, 6, 9] ] 
         */


        Scanner sc = new Scanner(System.in);
 	   int r= sc.nextInt();
 	   int c=sc.nextInt();
	   int f[][] = new int [r][c];
	   for(int i=0;i<r;i++){
	       for(int j=0;j<c;j++){
	           f[i][j]=sc.nextInt();
	       }
	   }
	   
	   int n[][] = new int[r][c];
	   
	   for(int i=0;i<r;i++){
	       for(int j=0;j<c;j++){
	           n[i][j]=f[j][i];
	       }
	   }
	   
	   
	   for(int i=0;i<r;i++){
	       for(int j=0;j<c;j++){
	           System.out.print(n[i][j]+" ");
	       }
	       System.out.println();
	   }

       sc.close();
    }
    
}

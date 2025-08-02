public class problem2 {
    public static void main(String[] args) {
        int n =7;
        for(int row=1;row<=n;row++){
            for(int s=n-row;s>=1;s--){
                System.out.print(" ");
            }
            for(int j=1;j<=row;j++){
                System.out.print(" ");
                System.out.print("*");
            }
            System.out.println();
        }
    }
}


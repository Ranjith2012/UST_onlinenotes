public class Probability {
    public static double Evennumber_probability(){
        int [] nums = {1,2,3,4,5,6};
        int c=0;
        int size = nums.length;
        for (int i=0;i<size;i++){
            if(nums[i]%2==0){
                c+=1;
            }
        }
        double res = (double)c/size;
        return res;
    }

    public static double number(){
        int [] nums={1,2,3,4,5,6};
        int c=0;
        int size = nums.length;
        for(int i=0;i<size;i++){
            if(nums[i]>4){
                c+=1;
            }
        }
        double res = (double)c/size;
        return res;
    }
    public static void main(String[] args) {
    System.out.println("Probability of even numbers");
       System.out.println(Evennumber_probability());
       System.out.println("Probability of number > 4");
       System.out.printf("%.1f",number());

    }
}


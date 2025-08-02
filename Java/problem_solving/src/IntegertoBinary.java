import java.util.ArrayList;
import java.util.List;

public class IntegertoBinary {
    public static void main(String[] args) {
        int num=45;
        List<Integer> bin = new ArrayList<>();
        int rem=0,i=0;
        while(num>0) {
            rem = num % 2;
            bin.add(rem);
            num = num / 2;
        }
            System.out.print(bin.reversed());

    }
}

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Isomorpic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
        String t = sc.nextLine();
        int len1 = s.length();
        int len2 = t.length();

        Map<Character,Character> m = new HashMap<>();
        for(int i=0;i<len1-1;i++){
            char s1 = s.charAt(i);
            char s2 = s.charAt(i);

            if(!m.containsKey(s1)){
                if(!m.containsValue(s2)){
                    m.put(s1,s2);
                }
                else{
                    System.out.println("It s not isomorpic");
                }
            }
            else{
                char n = m.get(s1);
                if(n!=s2){
                    System.out.println("It s not isomorpic");
                }
            }
        }
        System.out.println("This is Isomorpic");
    }
}

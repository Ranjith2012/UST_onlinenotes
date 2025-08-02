import java.util.HashMap;
import java.util.Map;

public class longestsubstring {
    public static void main(String[] args) {
        String s = "abcdefc";
        int i=0,j=0;
        int len = s.length();
        int c=0,maxx=0;
        int star=0;
        HashMap<Character,Integer> m = new HashMap<>();
        while(j<len){
            if (m.get(s.charAt(j))!=null){
                m.remove(s.charAt(i));
                i++;
            }
            m.put(s.charAt(j), j);
            c=j-i+1;
            star=i;
            j++;    
            maxx=Math.max(c,maxx);  
        }
        System.out.println(maxx);
        System.out.println(s.substring(star, j-1));
        
    }
}

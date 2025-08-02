public class longestpalindromestring {
    public static void main(String[] args) {
        String s ="abcbabaacaab";
        String lss="";
        for(int i=1;i<s.length();i++){
            int l=i;
            int r=i;
            while (s.charAt(l)==s.charAt(r)) {
                l--;
                r++;
                if(l==-1 || r==s.length()){
                    break;
                }
            }
            String pal=s.substring(l+1, r);
            if (pal.length()>lss.length()){
                lss=pal;
            }
            l=i-1;
            r=i;
            while(s.charAt(l)==s.charAt(r)){
                r++;
                l--;
                if(l==-1 || r==s.length()){
                    break;
                }
            }
            pal = s.substring(l+1, r);
            if (pal.length()>lss.length()){
                lss=pal;
            }
        }
        System.out.println(lss);
    }
}

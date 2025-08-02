
public class palindrometwopointer
{
	public static void main(String[] args) {
		String s= "radar";
		int r=s.length()-1,l=0;
		boolean res=true;
		while(l<r){
		    if (s.charAt(l)!=s.charAt(r)){
		        res=false;
		        break;
		    }
		    l++;
		    r--;
		}
		if(res){
		    System.out.print("Is an painrome");
		}
        else{
            System.out.println("Not");
        }		
	}
}
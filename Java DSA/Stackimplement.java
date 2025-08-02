import java.util.Iterator;
import java.util.Stack;

/**
 * Stack
 */
public class Stackimplement {
        public static void main(String[] args) {
            //wrapper class <Integer>
            Stack <Integer> s = new Stack<>();

            //insert values in stack
            s.push(10);
            s.push(7);
            s.push(34);
            s.push(12);
            System.out.println(s);

            //delete or remove the element top of the stack
            s.pop(); 
            System.out.println(s);

            //peek element
            int a = s.peek();
            System.out.println(a);

            //Stack is empty
            boolean res = s.isEmpty();
            System.out.println(res);
            
            //search element this only return index 1 to n
            int find = s.search(7);
            System.out.println(find);

            //Iterate the element all values in stack
            Iterator it = s.iterator();
            while(it.hasNext()){ //hasNext() used to check the net value is present in stack return boolean
                Object s2 = it.next();
                System.out.print(s2+" ");
            }

            // Size of the stack
            System.out.println();
            System.out.println(s.size());

            //sort the stack
            s.sort(null);
            System.out.println(s);
        }
}
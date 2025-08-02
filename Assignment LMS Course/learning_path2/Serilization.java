import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Banking implements Serializable{
    private String name;
    private long number;
    private String IFSC_Code;
    private int amount;

    Banking(String name,long number,String IFSC_Code,int amount){
        this.name=name;
        this.number=number;
        this.IFSC_Code=IFSC_Code;
        this.amount=amount;
    }
    void display(){
        System.out.println("Customer Name : "+name);
        System.out.println("Customer Phone Number : "+number);
        System.out.println("branch Code : "+IFSC_Code);
        System.out.println("Total Bank Balnce : "+amount);
    }
}
public class Serilization {
    public static void main(String[] args) {
        Banking obj1 = new Banking("Mani", 63895869L, "SULUR", 120000);
        Banking obj2 = new Banking("Sabi", 9758484L,"ONDI", 600000);
        Banking obj3 = new Banking("Nidya", 76858574L, "SIDCO", 1200);

        try{
            FileOutputStream fileout= new FileOutputStream("D:\\UST\\Assignment LMS Course\\learning_path2\\newfile.txt");
            ObjectOutputStream Objout = new ObjectOutputStream(fileout);
            Objout.writeObject(obj1);
            Objout.writeObject(obj2);
            Objout.writeObject(obj3);
            Objout.close();
            System.out.println("The serilaization executed");
        }
        catch(Exception e){
            System.out.println(e);
        }

        // Deserilization
    }
}

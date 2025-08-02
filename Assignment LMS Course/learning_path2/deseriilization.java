import java.io.FileInputStream;
import java.io.ObjectInputStream;
class deseriilization{
    public static void main(String[] args) {
        try{
            FileInputStream filein = new FileInputStream("D:\\UST\\Assignment LMS Course\\learning_path2\\newfile.txt");
            ObjectInputStream out = new ObjectInputStream(filein);
            Banking m = (Banking) out.readObject();
            Banking s = (Banking) out.readObject();
            Banking n = (Banking) out.readObject();
            m.display();
            s.display();
            n.display();
            out.close();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
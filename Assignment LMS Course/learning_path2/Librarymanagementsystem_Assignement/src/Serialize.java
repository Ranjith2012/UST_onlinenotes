import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Serialize{
    public static void main(String[] args) {
        try {
            FileInputStream f = new FileInputStream("book.txt");
            ObjectInputStream obj = new ObjectInputStream(f);
            Libra n = (Libra) obj.readObject();
            Member m = (Member) obj.readObject();
            System.out.println("Deserialization Data");
            n.display_book();
            m.displayMemberInfo();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

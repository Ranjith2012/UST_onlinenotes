import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

class Book implements Serializable {
    private String ISBN;
    private String title;
    private String author;
    private int price;
    private int aval;
    private String genre;

    Book(String ISBN,String title, String author, int price, int aval, String genre){
        this.ISBN=ISBN;
        this.title=title;
        this.author=author;
        this.price=price;
        this.aval=aval;
        this.genre=genre;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getAval() {
        return aval;
    }

    public void setAval(int aval) {
        this.aval = aval;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "Book{" +
                "ISBN='" + ISBN + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", price=" + price +
                ", avalibility=" + aval +
                ", genre='" + genre + '\'' +
                '}';
    }
}


class Libra implements Serializable {
    private List<Book> list_book = new ArrayList<>();
    private String Lib_name;
    private String address;

    public String getLib_name() {
        return Lib_name;
    }

    public void setLib_name(String lib_name) {
        Lib_name = lib_name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void add_book(Book book) {
        list_book.add(book);
    }
    public void remove_book(String ISBN){
        for (Book i : list_book){
            if(i.getISBN().equals(ISBN)){
                list_book.remove(i);
                break;
            }
        }
    }
    public void display_book(){
        for(Book n : list_book){
            System.out.println(n);
        }
    }
}

class Member extends Libra {
    private int ID;
    private String name;
    private List<Book> bor_book;
    private int quaty;


    public Member(int ID, String name,int quaty) {
        this.ID=ID;
        this.name=name;
        this.quaty=quaty;
    }
    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuaty() {
        return quaty;
    }

    public void setQuaty(int quaty) {
        this.quaty = quaty;
    }
    void displayMemberInfo() {
        System.out.println("Member ID: " + ID);
        System.out.println("Member Name: " + name);
        System.out.println("genre of book "+quaty);
    }
}



public class Main {
    public static void main(String[] args) {
        Book b =new Book("A12","Science","Jack",200,2,"School");

        Libra l = new Libra();
        l.add_book(b);
        l.display_book();

        Member n = new Member(89,"mani",5);
        n.displayMemberInfo();


        //serialization
        try {
            FileOutputStream f = new FileOutputStream("book.txt");
            ObjectOutputStream obj = new ObjectOutputStream(f);
            obj.writeObject(l);
            obj.writeObject(n);

        } catch (Exception e) {
            System.out.println(e);
        }

    }
}
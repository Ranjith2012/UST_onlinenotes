import java.lang.classfile.instruction.StackInstruction;

class departement{
    int dep_code;
    String dep_name;
    String loc;
    int year;

    departement(int dep_code, String dep_name, String loc,int year ){
        this.dep_code=dep_code;
        this.dep_name=dep_name;
        this.loc=loc;
        this.year=year;
    }

    void dep_display(){
        System.out.println("Depatement code"+dep_code);
        System.out.println("Departement name"+dep_name);
        System.out.println("Departement loc "+loc);
        System.out.println("Depatement founded year"+year);
    }
}
class Teaching_Staff{
    String name;
    String staff_id;
    String qualification;
    String dof;
    String dep;
    Teaching_Staff(String name, String staff_id, String qualification,String dof, String dep ){
        this.name=name;
        this.staff_id=staff_id;
        this.dep=dep;
        this.dof=dof;
        this.qualification=qualification;
    }
    void teac_display(){
        System.out.println("Staff name"+name);
        System.out.println("staff ID "+staff_id);
        System.out.println("Staff dep "+dep);
        System.out.println("Staff DOF "+dof);
        System.out.println("Staff qual "+qualification);
    }
}

/*""Student_Details"". The details include student id, name, mobile
number, email ID, and the department code in which the student has
been enrolled and the teacher code handling 4 subjects.  */
class Student_Details{
    String name;
    String ID;
    String email;
    long number;
    String dep_code;
    
    Student_Details(String name,String ID,String email,long number,String dep_code){
        this.name=name;
        this.ID=ID;
        this.email=email;
        this.number=number;
        this.dep_code=dep_code;
    }

    void stu_display(){
        System.out.println("Student name "+name);
        System.out.println("Student ID "+ID);
        System.out.println("Student email "+email);
        System.out.println("Student number "+number);
        System.out.println("Student dep_code "+dep_code);
    }
}

class marks{
    String ID;
    String name;
    int[] mark= new int[4];

    marks(String ID,String name,int[] mark){
        this.ID=ID;
        this.name=name;
        this.mark=mark;
    }

    int total(){
        int tot=0;
        for(int n :mark){
            tot=n+tot;
        }
        return tot;
    }

    void mark_display(){
        System.out.println("Student name "+name);
        System.out.println("Student ID "+ID);
        System.out.println("taotal mark "+total());

    }
}

class Assignement1{
    public static void main(String[] args) {
        departement dep1 = new departement(121, "ECE", "Covai", 1947);
        departement dep2 = new departement(124, "AI", "KCE", 2004);

        Teaching_Staff t1= new Teaching_Staff("Sakunthla", "143", "Bsc English", "20/12", "English");
        Teaching_Staff t2 = new Teaching_Staff("Sathya","AI12", "B.tech IT","12/2020","AIDS");

        Student_Details s1=new Student_Details("Main", "121", "h@gmail.com", 4564587545L, "AI2024");
        Student_Details s2 = new Student_Details("hari", "123", "hr@gmail.com", 12548956985L, "AI2024");

        marks m1 = new marks("121","mani", new int[]{89,90,70,87});
        marks m2 = new marks("123","hari", new int[]{88,90,70,67});

        System.out.println("---- Department Details ----");
        dep1.dep_display();
        System.out.println();
        dep2.dep_display();

        System.out.println("\n---- Teaching Staff Details ----");
        t1.teac_display();
        System.out.println();
        t2.teac_display();

        System.out.println("\n---- Student Details ----");
        s1.stu_display();
        System.out.println();
        s2.stu_display();

        System.out.println("\n---- Student Marks ----");
        m1.mark_display();
        System.out.println();
        m2.mark_display();

    }
}















class Assignement1 {

    public static void main(String[] args) {
        
    }
}
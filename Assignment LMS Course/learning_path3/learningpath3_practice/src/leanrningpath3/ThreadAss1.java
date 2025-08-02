package com.leanrningpath3;

class Employee implements Runnable{
    String name;
    int Id;
    String dep;
    public Employee(String name, int Id, String dep){
        this.dep=dep;
        this.Id=Id;
        this.name=name;
    }
    public void run(){
        System.out.println("name of employee "+name);
        System.out.println("Employee ID "+Id);
        System.out.println("Departement "+dep);
        try{
            Thread.sleep(2000);
        }catch (Exception e){
            System.out.println(e);
        }
    }

}
public class ThreadAss1 {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Ranjith",120,"AIDS");
        Employee emp2 = new Employee("Mani",121,"AIDS");
        Employee emp3 = new Employee("Hari",122,"DECE");

        Thread[] th = new Thread[3];

        th[0] = new Thread(emp1);
        th[1] = new Thread(emp2);
        th[2]= new Thread(emp3);


        for (Thread thread : th) {
            thread.start();
        }

    }

}

package com.learningpath4_DataStructures;

class Que{
    int [] q = new int [5];
    int front =0, rear=0;

    void enqueue(int data){
        if(rear== q.length){
            System.out.println("queue is Full");
        }
        else{
            q[rear]=data;
            rear=(rear+1)%q.length;
        }
    }
    void denqueue(){
        if(rear==front){
            System.out.println("Queue No element");
        }
        else{
            q[front]=0;
            front= (front+1)%q.length;
        }
    }
    void show(){
        for(int i : q){
            System.out.print(i+"->");
        }
    }
}

//class Que{
//    int [] q = new int [5];
//    int front =q.length-1, rear=q.length-1;
//
//    void enqueue(int data){
//        if(front <0){
//            System.out.println("queue is Full");
//        }
//        else{
//            q[front]=data;
//            front=(front-1)%q.length;
//        }
//    }
//    void denqueue(){
//        if(rear==front){
//            System.out.println("Queue No element");
//        }
//        else{
//            q[rear]=0;
//            rear = (rear-1) % q.length;
//        }
//    }
//    void show(){
//        for(int i : q){
//            System.out.print("->"+i);
//        }
//    }
//}

public class QueueDSA {
    public static void main(String[] args) {

        Que n = new Que();
        n.enqueue(10);
        n.enqueue(145);
        n.enqueue(1090);
        n.enqueue(134);
        n.enqueue(112);

        n.denqueue();
        n.denqueue();
        n.enqueue(1125);
        n.enqueue(15);
        n.show();
    }
}

package com.learningpath4_DataStructures;


class DoubleQue{
    int [] q = new int [5];
    int front =0, rear=0;

    void Insert_at_front(int data){
        if(rear== q.length){
            System.out.println("queue is Full");
        }
        else{
            q[rear]=data;
            rear=(rear+1)%q.length;
        }
    }

    void Insert_at_end(int data){
        if(rear<0 || rear==q.length){
            System.out.println("Can't Insert at end");
        }
        else{
            q[rear]=data;
            rear++;
        }
    }
    void delete_at_end(){
        if(rear<0){
            System.out.println("Can't delete");
        }
        else{
            rear--;
            q[rear]=0;
        }
    }
    void delete_at_front(){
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


public class DoubleEndedqueue {
    public static void main(String[] args) {

        DoubleQue n = new DoubleQue();

        //front end
        n.Insert_at_front(20);
        n.Insert_at_front(78);
        n.Insert_at_front(54);

        n.delete_at_front();

        //back end
//        n.Insert_at_end(34);
//        n.Insert_at_end(56);
//        n.Insert_at_end(334);
//        n.Insert_at_end(4);
//        n.Insert_at_end(4);
//
//        n.delete_at_end();

        n.show();
    }
}

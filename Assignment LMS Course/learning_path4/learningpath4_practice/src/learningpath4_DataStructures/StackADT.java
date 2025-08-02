package com.learningpath4_DataStructures;

class Stackmain{
    int [] s = new int [5];
    int top=0;
    void push(int data){
        if(top==s.length){
            System.out.println("Stack is full");
        }
        else {
            s[top] = data;
            top++;
        }
    }
    void pop(){
        if(top<=0){
            System.out.println("Stack is no element");
        }
        else {
            top--;
            s[top] = 0;
        }

    }

    public void peek(){
        if(top<=0){
            System.out.println("Stack is no element");
        }
        else{
            System.out.println(s[top-1]);
        }
    }

    void show()
    {
        for(int n :s){
            System.out.println(n);
        }
    }


    void search(int data){
        int i=0;
        while(i<s.length){
            if(s[i]==data) {
                System.out.println("Element Searched "+i);
            }
            i+=1;
        }
    }

}


public class StackADT {

    public static void push(int data){

    }
    public static void main(String[] args) {
        Stackmain st = new Stackmain();
        st.push(20);
        st.push(50);
        st.push(70);
        st.push(10);
        st.push(2);



        st.show();

        System.out.println("Search element");
        st.search(50);

        System.out.println("Peek element");
        st.peek();


    }
}

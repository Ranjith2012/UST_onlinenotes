package com.learningpath4_DataStructures;

import java.util.*;

class Node{
    int data;
    Node next;
}

class LList {

    Node head = null;

    void insert(int data) {
        Node node = new Node();
        node.data = data;
        node.next = null;

        if (head == null) {
            head = node;
        } else {
            Node n = head;
            while (n.next != null) {
                n = n.next;
            }
            n.next = node;
        }
    }


    void insertAtstart(int data) {
        Node node = new Node();
        node.data = data;
        node.next = null;

        node.next = head;
        head = node;
    }

    void insertAtindexposition(int index, int data) {
        Node node = new Node();
        node.data = data;
        node.next = null;

        if (index == 0) {
            insertAtstart(data);
        } else {
            Node n = head;
            for (int i = 0; i < index - 1; i++) {
                n = n.next;
            }
            node.next = n.next;
            n.next = node;
        }
    }


    void deleteIndex(int index) {
        if (index == 0) {
            head = head.next;
        } else {
            Node n = head;
            for (int i = 0; i < index - 1; i++) {
                n = n.next;
            }

            Node n1 = null;
            n1 = n.next;
            n.next = n1.next;
        }
    }

    void show() {
        Node node = head;
        while (node.next != null) {
            System.out.print(node.data + "->");
            node = node.next;
        }
        System.out.print(node.data);
    }


    void search_ele(int data) {
        Node curnode = head;
        boolean f = false;
        while (curnode.next != null) {
            if (curnode.data == data) {
                f = true;
                break;
            } else {
               curnode = curnode.next;
            }
        }
        if(curnode.data==data){
            f=true;
        }
        if (f == true) {
            System.out.println(curnode.data);
        } else {
            System.out.println("Element Not present");
        }
    }

}

public class LinkedListDS {

    public static void main(String[] args) {
        LList list = new LList();
        list.insert(20);
        list.insert(40);
        list.insert(60);
        list.insert(2);
        list.insert(80);
        list.insertAtstart(50);

        list.insertAtindexposition(2, 80);

        list.deleteIndex(2);

        list.search_ele(20);

        list.show();

    }
}

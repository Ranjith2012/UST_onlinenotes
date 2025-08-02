package com.learningpath4_DataStructures;


import java.util.*;

class graph{
    protected Map<Integer,List<Integer>> new_graph;

    graph(){
        this.new_graph = new HashMap<>();
    }

    void add_vertices(int ver){
        new_graph.put(ver, new LinkedList<>());
    }

    void add_edges(int sou, int des){
        new_graph.get(sou).add(des);
        new_graph.get(des).add(sou);
    }

    void remove_vertex(int ver){
        new_graph.remove(ver);

        for(List<Integer> n : new_graph.values()){
            n.remove((Integer) ver);
        }
    }

    void display(){
        for(int i=1;i< new_graph.size();i++){
            System.out.println(i+" "+new_graph.get(i));
        }

    }


    void DFSIterative_approach(int startvertex){
        Set<Integer> set = new HashSet<>();
        Stack<Integer> stack = new Stack<>();

        stack.push(startvertex);
        System.out.println("Elements in graph : ");
        while(!stack.isEmpty()){
            int current = stack.pop();
            System.out.print(current+" ");
            set.add(current);
            for(int n : new_graph.getOrDefault(current,Collections.emptyList())){
                if(!set.contains(n)){
                    stack.push(n);
                }
            }
        }
    }

    void BFS_Using_queue(int start){
        Set<Integer> set = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        queue.add(start);
        set.add(start);

        System.out.println("Elements in graph : ");
        while(!queue.isEmpty()){

            int current = queue.poll();
            System.out.print(current+" ");

            for(int i : new_graph.getOrDefault(current,Collections.emptyList())){
                if(!set.contains(i)){
                    set.add(i);
                    queue.add(i);
                }
            }
        }

    }
}


public class Graph_using_AdjectList {
    public static void main(String[] args) {

        graph g = new graph();
        g.add_vertices(1);
        g.add_vertices(2);
        g.add_vertices(3);
        g.add_vertices(4);

        g.add_edges(1,2);
        g.add_edges(3,2);
        g.add_edges(2,4);
        g.add_edges(4,1);

        g.DFSIterative_approach(1);
        System.out.println();
        g.BFS_Using_queue(2);
    }
}

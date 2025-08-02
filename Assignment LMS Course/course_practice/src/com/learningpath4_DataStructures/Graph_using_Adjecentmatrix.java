package com.learningpath4_DataStructures;

class new_graph{
    private int arr[][];
    int ver;

    new_graph(int ver){
        this.ver=ver;
        arr= new int [ver][ver];
    }


    void new_edges(int i,int j){
        arr[i][j]=1;
        arr[j][i]=1;
    }

    void remove_edges(int i,int j){
        arr[i][j]=0;
        arr[j][i]=0;
    }

    void add_new_vertices(){
        int new_arr[][] = new int[ver+1][ver+1];

        for(int i=0;i<ver;i++){
            for(int j=0;j<ver;j++){
                new_arr[i][j]=arr[i][j];
            }
        }
        arr=new_arr;
        ver++;
    }


    void remove_vertices(int v){
        int [][] new_arr = new int [ver-1][ver-1];
        for(int i=0;i<ver;i++){
            for(int j=0;j<ver;j++){
                if(i!=v &&j!=v) {
                    new_arr[i][j] = arr[i][j];
                }
            }
        }
        arr=new_arr;
        ver--;
    }


}

public class Graph_using_Adjecentmatrix {
    public static void main(String[] args) {
        new_graph g = new new_graph(5);
        g.new_edges(3,1);
    }
}

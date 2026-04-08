package com.tictactoe.models;

public class Board {
    private char[][] grid;
    private int dimension;

    public Board(int size){
        grid = new char[size][size];
        dimension = size;
    }

    //getter and Setter

    public void displayBoard(){
        for(int i = 0; i < dimension; i++){
            for(int j = 0; j < dimension; j++){
                System.out.print(grid[i][j] + " ");
            }

            System.out.println();
        }
    }
}

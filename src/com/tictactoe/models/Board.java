package com.tictactoe.models;

import com.tictactoe.enums.Symbols;

public class Board {
    private Symbols[][] grid;
    private int dimension;

    public Board(int size){
        grid = new Symbols[size][size];
        dimension = size;
    }

    //getter and Setter
    public int getDimension(){
        return dimension;
    }

    public Symbols getCellSymbol(int i, int j){
        return grid[i][j];
    }

    public void displayBoard(){
        for(int i = 0; i < dimension; i++){
            for(int j = 0; j < dimension; j++){
                System.out.print((grid[i][j] == null ? "-" : grid[i][j]) + " ");
            }

            System.out.println();
        }
    }

    public boolean isFull(){
        for(int i = 0; i < dimension; i++){
            for(int j = 0; j < dimension; j++){
                if(grid[i][j] == null){
                    return false;
                }
            }
        }

        return true;
    }

    public boolean isCellEmpty(Move move){
        int row = move.getRow();
        int col = move.getColumn();

        if(grid[row][col] == null){
            return true;
        }

        return false;
    }

    public boolean isMoveValid(Move move){
        int row = move.getRow();
        int col = move.getColumn();

        if(row < 0 || row >= dimension || col < 0 || col >= dimension){
            return false;
        }

        return true;
    }

        public void placeMove(Move move, Symbols symbol){
        int row = move.getRow();
        int col = move.getColumn();

        grid[row][col] = symbol;
    }

    
}

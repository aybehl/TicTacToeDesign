package com.tictactoe.strategies;

import com.tictactoe.enums.Symbols;
import com.tictactoe.models.Board;
import com.tictactoe.models.Move;

public class ConventionalWinnerSelectionStrategy implements IWinnerSelectionStrategy{

    @Override
    public boolean checkWinner(Board board, Move move, Symbols symbol) {
        int row = move.getRow();
        int col = move.getColumn();
        int size = board.getDimension();

        //Check if 'row' has same symbols
        boolean rowStatus = true;
        for(int i = 0; i < size; i++){
            if(board.getCellSymbol(row, i) != symbol){
                rowStatus = false;
            }
        }

        if(rowStatus){
            return true;
        }

        //Check if 'col' has same symbols
        boolean colStatus = true;
        for(int i = 0; i < size; i++){
            if(board.getCellSymbol(i, col) != symbol){
                colStatus = false;
            }
        }

        if(colStatus){
            return true;
        }

        if(row == col){
            //Check if diagonal has same symbols
            boolean diagonalStatus = true;
            for(int i = 0; i < size; i++){
                if(board.getCellSymbol(i, i) != symbol){
                    diagonalStatus = false;
                }
            }

            if(diagonalStatus){
                return true;
            }
        }

        if(row + col == size - 1){
            //Check if diagonal has same symbols
            boolean antiDiagonalStatus = true;
            for(int i = 0; i < size; i++){
                if(board.getCellSymbol(i, (size - 1) - i) != symbol){
                    antiDiagonalStatus = false;
                }
            }

            if(antiDiagonalStatus){
                return true;
            }
        }

        return false;
    }
}

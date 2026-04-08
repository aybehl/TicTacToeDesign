package com.tictactoe.models;

import com.tictactoe.enums.Symbols;

public class HumanPlayer extends Player {
    
    public HumanPlayer(Symbols symbol){
        super(symbol);
    }

    @Override
    void makeMove(Board board) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'makeMove'");
    }
}

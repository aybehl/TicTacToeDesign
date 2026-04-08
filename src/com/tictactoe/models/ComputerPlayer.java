package com.tictactoe.models;

import com.tictactoe.enums.Symbols;

public class ComputerPlayer extends Player {

    public ComputerPlayer(Symbols symbol){
        super(symbol);
    }

    @Override
    void makeMove(Board board) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'makeMove'");
    }

}
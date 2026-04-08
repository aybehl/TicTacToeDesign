package com.tictactoe.models;

import com.tictactoe.enums.Symbols;

abstract public class Player {
    private Symbols symbol;

    public Player(Symbols symbol){
        symbol = symbol;
    }

    abstract void makeMove(Board board);
}

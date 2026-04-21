package com.tictactoe.models.Players;

import com.tictactoe.enums.Symbols;
import com.tictactoe.models.Board;
import com.tictactoe.models.Move;

abstract public class Player {
    protected Symbols symbol;
    protected String name;

    public Player(Symbols symbol, String name){
        this.symbol = symbol;
        this.name = name;
    }

    public Symbols getSymbol(){
        return symbol;
    }

    public String getName(){
        return name;
    }


    public abstract Move makeMove(Board board);
}

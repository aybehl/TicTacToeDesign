package com.tictactoe.models.Players;

import com.tictactoe.enums.Symbols;
import com.tictactoe.models.Board;
import com.tictactoe.models.Move;
import com.tictactoe.strategies.IMakeMoveStrategy;

public class ComputerPlayer extends Player {
    private IMakeMoveStrategy iMakeMoveStrategy;

    public ComputerPlayer(Symbols symbol, IMakeMoveStrategy iMakeMoveStrategy){
        super(symbol, "");
        this.iMakeMoveStrategy = iMakeMoveStrategy;
    }

    @Override
    public Move makeMove(Board board) {
        return iMakeMoveStrategy.makeMove(board);
    }

}
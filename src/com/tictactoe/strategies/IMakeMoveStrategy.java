package com.tictactoe.strategies;

import com.tictactoe.models.Board;
import com.tictactoe.models.Move;

public interface IMakeMoveStrategy {
    public Move makeMove(Board b);
}

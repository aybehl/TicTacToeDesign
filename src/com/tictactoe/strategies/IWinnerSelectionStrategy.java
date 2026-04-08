package com.tictactoe.strategies;

import com.tictactoe.enums.Symbols;
import com.tictactoe.models.Board;
import com.tictactoe.models.Move;

public interface IWinnerSelectionStrategy {
    public boolean checkWinner(Board board, Move move, Symbols symbol);
}


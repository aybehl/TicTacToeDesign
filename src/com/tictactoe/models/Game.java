package com.tictactoe.models;

import java.util.*;

import com.tictactoe.models.Players.Player;
import com.tictactoe.strategies.IWinnerSelectionStrategy;

public class Game {
    private Board board;
    private List<Player> players;
    private int currentPlayerIndex;
    private Player winner;
    private IWinnerSelectionStrategy iWinnerSelectionStrategy;

    public Game(int dimension, List<Player> players, IWinnerSelectionStrategy iWinnerSelectionStrategy){
        board = new Board(dimension);
        this.players = players;
        currentPlayerIndex = 0;
        this.iWinnerSelectionStrategy = iWinnerSelectionStrategy;
    }

    public void run(){
        int totalTurns = board.getDimension() * board.getDimension();

        int turn = 0;
        while(turn < totalTurns){
            //Display board
            board.displayBoard();

            Player currPlayer = players.get(currentPlayerIndex);

            Move move = currPlayer.makeMove(board);

            if(!board.isMoveValid(move) || !board.isCellEmpty(move)){
                System.out.println("This is an invalid move, please try again!");
                continue;
            }

            board.placeMove(move, currPlayer.getSymbol());

            if(iWinnerSelectionStrategy.checkWinner(board, move, currPlayer.getSymbol())){
                System.out.println("We have a Winner");
                board.displayBoard();
                if(currPlayer.getName().isEmpty()){
                    System.out.println("Computer wins!");
                } else{
                    System.out.println(currPlayer.getName() + " wins!");
                }
                winner = currPlayer;
                break;
            }

            if(board.isFull()){
                System.out.println("Its a draw!");
                break;
            }

            turn++;
            currentPlayerIndex = (currentPlayerIndex + 1) % 2;
        }
    }
}

package com.tictactoe.models.Players;

import java.util.Scanner;

import com.tictactoe.enums.Symbols;
import com.tictactoe.models.Board;
import com.tictactoe.models.Move;

public class HumanPlayer extends Player {
    private String name;
    private Scanner scanner = new Scanner(System.in);

    public HumanPlayer(Symbols symbol, String name){
        super(symbol, name);
        this.name = name;
    }

    @Override
    public Move makeMove(Board board) {
        System.out.println(name + "'s turn (" + symbol + ")");
        System.out.println("Enter row: ");
        int row = scanner.nextInt();
        
        System.out.println("Enter column: ");
        int col = scanner.nextInt();

        return new Move(row, col);
    }
}

package com.tictactoe.models;

import java.util.*;

public class Game {
    private Board board;
    private List<Player> players;

    public Game(int dimension, List<Player> players){
        board = new Board(dimension);
        
    }
}

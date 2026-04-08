package com.tictactoe.factories;

import java.util.ArrayList;
import java.util.Arrays;

import javax.naming.InvalidNameException;

import java.util.*;

import com.tictactoe.enums.*;
import com.tictactoe.models.Game;
import com.tictactoe.models.Player;

public class GameFactory {
    public static Game launch(int dimensions, PlayerType playerType1, PlayerType playerType2) throws InvalidNameException{
        Player player1 = PlayerFactory.createPlayer(playerType1, Symbols.X);
        Player player2 = PlayerFactory.createPlayer(playerType2, Symbols.O);
        List<Player> players = new ArrayList<>(Arrays.asList(player1, player2));
        return new Game(dimensions, players);
    }
}

package com.tictactoe.factories;

import java.util.ArrayList;
import java.util.Arrays;

import java.util.*;

import com.tictactoe.configs.GameConfig;
import com.tictactoe.configs.PlayerConfig;
import com.tictactoe.models.Game;
import com.tictactoe.models.Players.Player;
import com.tictactoe.strategies.ConventionalWinnerSelectionStrategy;

public class GameFactory {
    public static Game launch(GameConfig gameConfig) {
        PlayerConfig playerConfig1 = gameConfig.getPlayer1Config();
        PlayerConfig playerConfig2 = gameConfig.getPlayer2Config();
        int boardSize = gameConfig.getBoardSize();

        Player player1 = PlayerFactory.createPlayer(playerConfig1);
        Player player2 = PlayerFactory.createPlayer(playerConfig2);
        List<Player> players = new ArrayList<>(Arrays.asList(player1, player2));
        return new Game(boardSize, players, new ConventionalWinnerSelectionStrategy());
    }
}

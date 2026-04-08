package com.tictactoe.factories;

import com.tictactoe.configs.PlayerConfig;
import com.tictactoe.models.Players.ComputerPlayer;
import com.tictactoe.models.Players.HumanPlayer;
import com.tictactoe.models.Players.Player;

public class PlayerFactory {

    public static Player createPlayer(PlayerConfig playerConfig) {
        switch(playerConfig.getPlayerType()){
            case HUMAN: 
                return new HumanPlayer(playerConfig.getSymbol(), playerConfig.getName()); 
            case COMPUTER: 
                return new ComputerPlayer(playerConfig.getSymbol(), MakeMoveFactory.createMakeMoveStrategy(playerConfig.getMoveType()));
            default: 
                throw new IllegalArgumentException("Invalid Player Type");
        }
    }
}
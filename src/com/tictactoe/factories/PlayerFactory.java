package com.tictactoe.factories;

import javax.naming.InvalidNameException;

import com.tictactoe.enums.*;

import com.tictactoe.models.ComputerPlayer;
import com.tictactoe.models.HumanPlayer;
import com.tictactoe.models.Player;

public class PlayerFactory {

    public static Player createPlayer(PlayerType playerType, Symbols symbol) throws InvalidNameException{
        switch(playerType){
            case HUMAN: 
                return new HumanPlayer(symbol); 
            case COMPUTER: 
                return new ComputerPlayer(symbol);
            default: 
                throw new InvalidNameException();
        }
    }
}
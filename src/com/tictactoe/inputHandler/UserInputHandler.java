package com.tictactoe.inputHandler;

import java.util.Scanner;

import com.tictactoe.configs.GameConfig;
import com.tictactoe.configs.PlayerConfig;
import com.tictactoe.enums.MoveTypes;
import com.tictactoe.enums.PlayerType;
import com.tictactoe.enums.Symbols;

public class UserInputHandler {
    private static Scanner scanner = new Scanner(System.in);

    public static GameConfig getGameConfig(){
        System.out.println("------WELCOME TO TIC TAC TOE--------");
        PlayerConfig p1 = null;
        PlayerConfig p2 = null;

        while(true){
            System.out.println("Select Game mode");
            System.out.println("1. Human vs Human");
            System.out.println("2. Human vs Computer");

            int choice = scanner.nextInt();

            if(choice == 1){
                p1 = getHumanPlayerConfig(1, Symbols.X);
                p2 = getHumanPlayerConfig(2, Symbols.O);
                break;
            } else if(choice == 2){
                p1 = getHumanPlayerConfig(1, Symbols.X);
                p2 = getComputerPlayerConfig(2, Symbols.O);
                break;
            } else {
                System.out.println("Invalid input, Try again!");
            }
        }

        System.out.println("Enter board size - ");
        int boardSize = scanner.nextInt();

        return new GameConfig(boardSize, p1, p2);
    }

    private static PlayerConfig getHumanPlayerConfig(int playerNumber, Symbols symbol){
        System.out.println("Player " + playerNumber + " - enter your name:" );
        String name = scanner.next();

        PlayerConfig playerConfig = new PlayerConfig(PlayerType.HUMAN, symbol);
        playerConfig.setName(name);

        System.out.println(name + ", you play with Symbol " + symbol);
        return playerConfig;
    }

     private static PlayerConfig getComputerPlayerConfig(int playerNumber, Symbols symbol){
        System.out.println("Player " + playerNumber + " is Computer, enter mode type:" );
        System.out.println("1. BASIC");
        System.out.println("2. AI");

        int choice = scanner.nextInt();
        
        PlayerConfig playerConfig = null;
        if(choice == 1){
            playerConfig = new PlayerConfig(PlayerType.COMPUTER, symbol);
            playerConfig.setMoveType(MoveTypes.BASIC);
        } else if(choice == 2){
            playerConfig = new PlayerConfig(PlayerType.COMPUTER, symbol);
            playerConfig.setMoveType(MoveTypes.AI);
        }

        System.out.println("Computer plays with Symbol " + symbol);
        return playerConfig;
    }

}

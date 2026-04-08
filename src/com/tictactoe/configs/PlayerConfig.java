package com.tictactoe.configs;

import com.tictactoe.enums.MoveTypes;
import com.tictactoe.enums.PlayerType;
import com.tictactoe.enums.Symbols;

public class PlayerConfig {
    private PlayerType playerType;
    private Symbols symbol;

    private String name;

    private MoveTypes moveType;

    public PlayerConfig(PlayerType playerType, Symbols symbol){
        this.playerType = playerType;
        this.symbol = symbol;
    }

    // Getters & setters
    public PlayerType getPlayerType() { return playerType; }
    public Symbols getSymbol() { return symbol; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public MoveTypes getMoveType() { return moveType; }
    public void setMoveType(MoveTypes moveType) {
        this.moveType = moveType;
    }
    
}

package com.tictactoe.configs;

public class GameConfig {
    private int boardSize;
    private PlayerConfig playerConfig1;
    private PlayerConfig playerConfig2;

    public GameConfig(int boardSize, PlayerConfig playerConfig1, PlayerConfig playerConfig2){
        this.boardSize = boardSize;
        this.playerConfig1 = playerConfig1;
        this.playerConfig2 = playerConfig2;
    }

    public int getBoardSize() { return boardSize; }
    public PlayerConfig getPlayer1Config() { return playerConfig1; }
    public PlayerConfig getPlayer2Config() { return playerConfig2; }
}

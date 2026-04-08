package com.tictactoe;

import com.tictactoe.configs.GameConfig;
import com.tictactoe.factories.GameFactory;
import com.tictactoe.inputHandler.UserInputHandler;
import com.tictactoe.models.Game;

public class Client {
    public static void main(String[] args) {
        GameConfig gameConfig = UserInputHandler.getGameConfig();

        Game game = GameFactory.launch(gameConfig);

        game.run();
    }
}




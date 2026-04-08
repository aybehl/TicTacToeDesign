package com.tictactoe.factories;

import com.tictactoe.enums.MoveTypes;
import com.tictactoe.strategies.AIMakeMoveStrategy;
import com.tictactoe.strategies.IMakeMoveStrategy;
import com.tictactoe.strategies.RandomMoveStrategy;

public class MakeMoveFactory {
    public static IMakeMoveStrategy createMakeMoveStrategy(MoveTypes type){
        switch(type){
            case BASIC: 
                return new RandomMoveStrategy();
            case AI:
                return new AIMakeMoveStrategy();
            default: 
                throw new IllegalArgumentException("Invalid Move Type");
        }
    }
}

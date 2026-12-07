package tictactoe;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PlayerTest {

    @Test
    void otherXTest(){
        assertEquals(Player.O, Player.X.other());
    }

    @Test
    void otherOTest(){
        assertEquals(Player.X, Player.O.other());
    }

}
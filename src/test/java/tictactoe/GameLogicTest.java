package tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameLogicTest {
    GameLogic g;

    @BeforeEach
    void init() {
        g = new GameLogic();
    }

    @Test
    void getCurrent() {
        assertEquals(Player.X, g.getCurrent());
    }

    @Test
    void getCell() {
        for (int i = 0; i < 9; i++) {
            assertNull(g.getCell(i)); // null
        }
    }

    @Test
    void makeMove() {
        //делаем удачный ход
        assertTrue(g.makeMove(0));// проверка что ход удачный
        assertEquals(Player.X, g.getCell(0));// в кретку помещен Х
        assertEquals(Player.O, g.getCurrent());// текущий игрок О

        //делаем повторный клик в туже клетку
        assertFalse(g.makeMove(0));// ход не удачный
        assertEquals(Player.X, g.getCell(0));// в клекте по прежниму Х
        assertEquals(Player.O, g.getCurrent());// текущий игрок по преждниму О

        //проверяем что ходы за пределы поля неудачные
        assertFalse(g.makeMove(-1));
        assertFalse(g.makeMove(9));

        //делаем удачный ход
        assertTrue(g.makeMove(5));
        // проверка что ход удачный
        assertEquals(Player.O, g.getCell(5));// в кретку помещен О
        assertEquals(Player.X, g.getCurrent());// текущий игрок Х
    }

    @Test
    void isFull() {
        assertFalse(g.isFull());   // false
        g.makeMove(0);
        assertFalse(g.isFull());    // false
        // заполним остальные
        int[] moves = {0, 1, 2, 4, 3, 5, 7, 6, 8};
        for (int m : moves) {
            g.makeMove(m);
        }
        assertTrue(g.isFull()); // true
    }

    @Test
    void getWinner012() {
        // X в верхней строке
        g.makeMove(0); // X
        g.makeMove(3); // O
        g.makeMove(1); // X
        g.makeMove(4); // O
        g.makeMove(2); // X
        assertEquals(Player.X, g.getWinner());//X в 0,1,2
    }

    @Test
    void getWinner036() {
        // O в левом столбце
        g.makeMove(1); // X
        g.makeMove(0); // O
        g.makeMove(4); // X
        g.makeMove(3); // O
        g.makeMove(8); // X
        g.makeMove(6); // O
        assertEquals(Player.O, g.getWinner());
    }

    @Test
    void getWinner048() {
        // диагональ X
        g.makeMove(0); // X
        g.makeMove(1); // O
        g.makeMove(4); // X
        g.makeMove(2); // O
        g.makeMove(8); // X
        assertEquals(Player.X, g.getWinner());
    }

    @Test
    void getNoWinner() {
        // нет победителя

        g.makeMove(0); // X
        g.makeMove(1); // O
        assertNull(g.getWinner());
    }

    @Test
    void getWinningLine() {

        g.makeMove(0);
        g.makeMove(3);
        g.makeMove(1);
        g.makeMove(4);
        g.makeMove(2);
        int[] line = g.getWinningLine();
        for (int i = 0; i < 3; i++) {
            assertEquals(i, line[i]);
        }
    }

    @Test
    void getNoWinningLine() {

        g.makeMove(0);
        g.makeMove(1);
        assertNull(g.getWinningLine());
    }


    @Test
    void isGameOverWithWin() {

        assertFalse(g.isGameOver());
        assertFalse(g.isDraw());
        g.makeMove(0);
        g.makeMove(3);
        g.makeMove(1);
        assertFalse(g.isDraw());
        assertFalse(g.isGameOver());
        g.makeMove(4);
        g.makeMove(2);
        assertFalse(g.isDraw());
        assertTrue(g.isGameOver());

        //нельзя делать ходы после окончания игры
        assertFalse(g.makeMove(5));
        assertNull(g.getCell(5));
    }


    @Test
    void isGameOverWithDraw() {
        // X:0, O:1, X:2, O:4, X:3, O:5, X:7, O:6, X:8

        int[] moves = {0, 1, 2, 4, 3, 5, 7, 6, 8};
        for (int m : moves) {
            g.makeMove(m);
        }
        assertTrue(g.isDraw());
        assertTrue(g.isGameOver());

        //нельзя делать ходы после окончания игры
        assertFalse(g.makeMove(2));
    }

    @Test
    void reset() {

        g.makeMove(0);
        g.makeMove(1);
        g.makeMove(2);
        //До сброса
        assertEquals(Player.X, g.getCell(0));  // X
        assertEquals(Player.O, g.getCurrent()); // O

        g.reset();
        //После сброса
        assertNull(g.getCell(0));   // null
        assertNull(g.getCell(1));   // null
        assertEquals(Player.X, g.getCurrent());  // X
        assertFalse(g.isGameOver()); // false
    }
}
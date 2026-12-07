package tictactoe;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
//        test1_Player();
//        test2_EmptyBoard();
//        test3_MakeMove();
//        test4_IsFull();
//        test5_GetWinner();
//        test6_WinningLine();
//        test7_GameOver();
//        test8_NoMoveAfterEnd();
//        test9_Reset();

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new TicTacToeFrame().show();
            }
        });
    }

    static void test1_Player() {
        System.out.println("--- Тест 1: Player ---");
        System.out.println("X.other() должен быть O: " + Player.X.other());
        System.out.println("O.other() должен быть X: " + Player.O.other());
    }

    static void test2_EmptyBoard() {
        System.out.println("--- Тест 2: Пустое поле ---");
        GameLogic g = new GameLogic();
        System.out.println("Текущий: " + g.getCurrent());          // X
        for (int i = 0; i < 9; i++) {
            System.out.println("Клетка " + i + ": " + g.getCell(i)); // null
        }
    }

    static void test3_MakeMove() {
        System.out.println("--- Тест 3: makeMove ---");
        GameLogic g = new GameLogic();
        System.out.println("Ход 0 (true): " + g.makeMove(0));      // true
        System.out.println("Клетка 0: " + g.getCell(0));            // X
        System.out.println("Ход 0 снова (false): " + g.makeMove(0)); // false
        System.out.println("Клетка 0 всё ещё: " + g.getCell(0));    // X (не изменилась)
        System.out.println("Ход -1 (false): " + g.makeMove(-1));    // false
        System.out.println("Ход 9 (false): " + g.makeMove(9));      // false
        System.out.println("Ход 5 (true): " + g.makeMove(5));       // true
        System.out.println("Клетка 5: " + g.getCell(5));            // O
    }

    static void test4_IsFull() {
        System.out.println("--- Тест 5: isFull ---");
        GameLogic g = new GameLogic();
        System.out.println("Пусто (false): " + g.isFull());   // false
        g.makeMove(0);
        System.out.println("Одна (false): " + g.isFull());    // false
        // заполним остальные (порядок любой)
        for (int i = 1; i < 9; i++) g.makeMove(i);
        System.out.println("Заполнено (true): " + g.isFull()); // true
    }

    static void test5_GetWinner() {
        System.out.println("--- Тест 6: getWinner ---");

        //  X в верхней строке
        GameLogic g = new GameLogic();
        g.makeMove(0); // X
        g.makeMove(3); // O
        g.makeMove(1); // X
        g.makeMove(4); // O
        g.makeMove(2); // X
        System.out.println("X в 0,1,2 → ожидалось X: " + g.getWinner());

        // O в левом столбце
        GameLogic g2 = new GameLogic();
        g2.makeMove(1); // X
        g2.makeMove(0); // O
        g2.makeMove(4); // X
        g2.makeMove(3); // O
        g2.makeMove(8); // X
        g2.makeMove(6); // O
        System.out.println("O в 0,3,6 → ожидалось O: " + g2.getWinner());

        // диагональ X
        GameLogic g3 = new GameLogic();
        g3.makeMove(0); // X
        g3.makeMove(1); // O
        g3.makeMove(4); // X
        g3.makeMove(2); // O
        g3.makeMove(8); // X
        System.out.println("X в 0,4,8 → ожидалось X: " + g3.getWinner());

        // нет победителя
        GameLogic g4 = new GameLogic();
        g4.makeMove(0); // X
        g4.makeMove(1); // O
        System.out.println("0,1 → ожидалось null: " + g4.getWinner());
    }

    static void test6_WinningLine() {
        System.out.println("--- Тест 10: getWinningLine ---");
        GameLogic g = new GameLogic();
        g.makeMove(0);
        g.makeMove(3);
        g.makeMove(1);
        g.makeMove(4);
        g.makeMove(2);
        int[] line = g.getWinningLine();
        System.out.println("Линия: " + java.util.Arrays.toString(line));  // [0, 1, 2]
        System.out.println("Победитель: " + g.getWinner());                 // X

        GameLogic g2 = new GameLogic();
        g2.makeMove(0);
        g2.makeMove(1);
        System.out.println("Нет линии: " + g2.getWinningLine());           // null
    }

    static void test7_GameOver() {
        System.out.println("--- Тест 7: isGameOver / isDraw ---");

        // 7.1 — пустое поле — не окончено
        GameLogic g = new GameLogic();
        System.out.println("Пусто (false): " + g.isGameOver());

        // 7.2 — победа — окончено, но не ничья
        GameLogic g2 = new GameLogic();
        g2.makeMove(0);
        g2.makeMove(3);
        g2.makeMove(1);
        g2.makeMove(4);
        g2.makeMove(2);   // X выиграл
        System.out.println("Победа X: gameOver=" + g2.isGameOver()
                + ", draw=" + g2.isDraw());   // true, false

        // 7.3 — ничья (заполнено без линии)
        // X O X
        // X O O
        // O X X
        GameLogic g3 = new GameLogic();
        int[] moves = {0, 1, 2, 4, 3, 5, 7, 6, 8};
        // X:0, O:1, X:2, O:4, X:3, O:5, X:7, O:6, X:8
        // проверим, что линии нет: строки: XOX, XOO, OXX — нет; столбцы: XXO, OOX, XOX — нет;
        // диагонали: 0,4,8 = X,O,X — нет; 2,4,6 = X,O,O — нет. Ничья.
        for (int m : moves) g3.makeMove(m);
        System.out.println("Ничья: gameOver=" + g3.isGameOver()
                + ", draw=" + g3.isDraw()
                + ", winner=" + g3.getWinner());  // true, true, null
    }

    static void test8_NoMoveAfterEnd() {
        System.out.println("--- Тест 8: Ходы после конца ---");
        GameLogic g = new GameLogic();
        g.makeMove(0);
        g.makeMove(3);
        g.makeMove(1);
        g.makeMove(4);
        g.makeMove(2);   // X выиграл
        System.out.println("Победитель: " + g.getWinner());   // X
        System.out.println("Ход 5 (false): " + g.makeMove(5)); // false
        System.out.println("Клетка 5 (null): " + g.getCell(5)); // null
    }

    static void test9_Reset() {
        System.out.println("--- Тест 9: reset ---");
        GameLogic g = new GameLogic();
        g.makeMove(0);
        g.makeMove(1);
        g.makeMove(2);
        System.out.println("До сброса, клетка 0: " + g.getCell(0));  // X
        System.out.println("До сброса, текущий: " + g.getCurrent()); // O
        g.reset();
        System.out.println("После сброса, клетка 0: " + g.getCell(0));   // null
        System.out.println("После сброса, клетка 1: " + g.getCell(1));   // null
        System.out.println("После сброса, текущий: " + g.getCurrent());  // X
        System.out.println("После сброса, isGameOver: " + g.isGameOver()); // false
    }
}

package tictactoe;

public class GameLogic {
    private static final int[][] LINES = {
            {0,1,2}, {3,4,5}, {6,7,8},
            {0,3,6}, {1,4,7}, {2,5,8},
            {0,4,8}, {2,4,6}
    };

    private final Player[] board = new Player[9];
    private Player current = Player.X;

    public Player getCurrent() { return current; }
    public Player getCell(int i) { return board[i]; }

    public boolean makeMove(int index) {
        if (isGameOver()) return false;
        if (index < 0 || index > 8) return false;
        if (board[index] != null) return false;
        board[index] = current;
        current = current.other();
        return true;
    }

    public boolean isFull() {
        for (int i = 0; i < 9; i++) if (board[i] == null) {
            return false;
        }
        return true;
    }

    public int[] getWinningLine() {
        for (int[] line : LINES) {
            Player a = board[line[0]];
            if (a != null && a == board[line[1]] && a == board[line[2]]) return line;
        }
        return null;
    }

    public Player getWinner() {
        int[] line = getWinningLine();
        return line == null ? null : board[line[0]];
    }

    public boolean isDraw() {
        return isFull() && getWinner() == null;
    }
    public boolean isGameOver() {
        return getWinner() != null || isDraw();
    }

    public void reset() {
        for (int i = 0; i < 9; i++) board[i] = null;
        current = Player.X;
    }
}

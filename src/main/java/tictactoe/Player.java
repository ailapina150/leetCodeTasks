package tictactoe;

public enum Player {
    X,
    O;

    Player other() {
        return this == Player.X ? Player.O : Player.X;
    }
}

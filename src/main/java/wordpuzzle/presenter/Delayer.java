package wordpuzzle.presenter;

public interface Delayer {
    void delay(int millis, Runnable action);
}
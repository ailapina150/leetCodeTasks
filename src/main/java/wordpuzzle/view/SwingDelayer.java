package wordpuzzle.view;

import wordpuzzle.presenter.Delayer;

import javax.swing.*;

public class SwingDelayer implements Delayer {

    @Override
    public void delay(int millis, final Runnable action) {
        Timer timer = new Timer(millis, e -> action.run());
        timer.setRepeats(false);
        timer.start();
    }
}

package wordpuzzle;

import wordpuzzle.model.GameSession;
import wordpuzzle.model.Shuffler;
import wordpuzzle.model.WordDeck;
import wordpuzzle.presenter.GamePresenter;
import wordpuzzle.view.GameFrame;
import wordpuzzle.view.SwingDelayer;
import wordpuzzle.view.SwingGameView;

import javax.swing.*;
import java.util.Random;

public class Main {
    void main() {
        SwingUtilities.invokeLater(() -> {
            WordDeck deck = new WordDeck(DefaultWords.create());
            GameSession session = new GameSession(deck, new Shuffler(new Random()));

            SwingGameView view = new SwingGameView();
            new GamePresenter(session, view, new SwingDelayer());

            new GameFrame(view).show();
        });
    }
}
package tamagotchi.util;

import tamagotchi.model.PetMood;
import tamagotchi.model.PetType;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class ImageLoader {
    private static final int SIZE = 200;
    private ImageLoader(){}

    public static ImageIcon load(PetType type, PetMood mood) {
        String filename = type.getPrefix() + "_" + mood.getSuffix() + ".jpg";
        String path = "/images/" + filename;

        URL url = ImageLoader.class.getResource(path);
        if (url == null) {
            System.err.println("Не найдена картинка: " + path);
            return null;
        }

        ImageIcon original = new ImageIcon(url);
        Image scaled = original.getImage().getScaledInstance(SIZE, SIZE, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }
}

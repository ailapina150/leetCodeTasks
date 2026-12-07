package org.example;

import javax.swing.*;
import java.awt.*;

public class GUI {
//    public static void main(String[] args) {
//        JFrame frame = new JFrame("My First GUI"); // Для окна нужна "рама" - Frame
//        // стандартное поведение при закрытии окна - завершение приложения
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setSize(300, 300); // размеры окна
//        frame.setLocationRelativeTo(null); // окно - в центре экрана
//        JButton button = new JButton("Press"); // Экземпляр класса JButton
//        // getContentPane() - клиентская область окна
//        frame.getContentPane().add(button); // Добавляем кнопку на Frame
//        frame.setVisible(true); // Делаем окно видимым
//    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("My First GUI");
        // добавляем панель
        JPanel buttonsPanel = new JPanel();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 300);
        frame.setLocationRelativeTo(null); // окно в центре экрана
        JButton start = new JButton("Старт");
        JButton stop = new JButton("Стоп");
        // добавляем кнопки на панель
        buttonsPanel.add(start);
        buttonsPanel.add(stop);
        // размещаем панель на Frame (верхняя часть)
        frame.getContentPane().add(BorderLayout.SOUTH, buttonsPanel);
        frame.setVisible(true);
    }
}


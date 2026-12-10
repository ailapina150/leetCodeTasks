package tamagotchi.ui;
import tamagotchi.model.pet.Pet;

import javax.swing.*;
import java.awt.*;

public class StatsPanel extends JPanel {
    private final StatRow hungerRow;
    private final StatRow energyRow;
    private final StatRow happinessRow;

    public StatsPanel() {
        setLayout(new GridLayout(3, 1, 5, 5));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Создаем строки
        hungerRow = new StatRow("Голод:", Color.ORANGE);
        energyRow = new StatRow("Энергия:", Color.BLUE);
        happinessRow = new StatRow("Радость:", Color.PINK);

        // Добавляем их на панель
        add(hungerRow);
        add(energyRow);
        add(happinessRow);
    }

    public void refresh(Pet pet) {
        // Обновляем через методы внутреннего класса
        hungerRow.setValue(pet.getStats().getHunger());
        energyRow.setValue(pet.getStats().getEnergy());
        happinessRow.setValue(pet.getStats().getHappiness());
    }

    private static class StatRow extends JPanel {
        private final JProgressBar bar;

        StatRow(String label, Color color) {
            super(new BorderLayout(5, 0));

            // Создаем шкалу
            bar = new JProgressBar(0, 100);
            bar.setStringPainted(true);
            bar.setForeground(color);

            // Создаем подпись
            JLabel textLabel = new JLabel(label);

            // Собираем
            add(textLabel, BorderLayout.WEST);
            add(bar, BorderLayout.CENTER);
        }

        // Метод для обновления значения
        public void setValue(int value) {
            bar.setValue(value);
        }
    }
}
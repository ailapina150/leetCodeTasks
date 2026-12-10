package tamagotchi.model;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PetStatsTest {
    @ParameterizedTest(name = "Голод: {0} + {1} = {2}")
    @CsvSource({
            "50, 20,  70",    // норма
            "90, 10, 100",    // ровно граница
            "95, 20, 100"     // выход за 100
    })
    void increaseHunger_correctlyUpdatesValue(int start, int amount, int expected) {
        PetStats stats = new PetStats(start, 50, 50);
        stats.increaseHunger(amount);
        assertEquals(expected, stats.getHunger());
    }

    @ParameterizedTest(name = "Голод: {0} - {1} = {2}")
    @CsvSource({
            "50, 20, 30",     // норма
            "10, 10,  0",     // ровно граница
            "5,  20,  0"      // выход за 0
    })
    void decreaseHunger_correctlyUpdatesValue(int start, int amount, int expected) {
        PetStats stats = new PetStats(start, 50, 50);
        stats.decreaseHunger(amount);
        assertEquals(expected, stats.getHunger());
    }
}
package tamagotchi.model.pet;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import tamagotchi.model.PetMood;
import tamagotchi.model.PetStats;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class PetTest {

    @ParameterizedTest
    @CsvSource({
            //  startH, startE, startS, expAlive, expH, expE, expS
            "50, 50, 50, true,  52, 49, 49",
            "97, 50, 50, true,  99, 49, 49",
            "98, 50, 50, false, 100, 49, 49",
            " 0,  2, 50, true,   2,  1, 49",
            " 0,  1, 50, false,  2,  0, 49"
    })
    void tick_Parameterized(int h, int e, int s,
                            boolean expAlive, int expH, int expE, int expS) {
        Pet p = new Cat("Test", new PetStats(h, e, s));
        p.tick();
        assertEquals(expAlive, p.isAlive());
        assertEquals(expH, p.getStats().getHunger());
        assertEquals(expE, p.getStats().getEnergy());
        assertEquals(expS, p.getStats().getHappiness());
    }

    @Test
    void deadDoesNotTick() {
        Pet p = new Cat("Test", new PetStats(98, 50, 50));
        p.tick();                                     // умер
        int h = p.getStats().getHunger();
        p.tick();                                     // мёртвый — ничего
        assertEquals(h, p.getStats().getHunger());
        assertFalse(p.isAlive());
    }

    @ParameterizedTest(name = "Hunger={0}, Energy={1}, Happiness={2} → {3}")
    @CsvSource({
            // hunger, energy, happiness, expected mood
            "50, 50, 50, HAPPY",      // всё в норме
            "81, 50, 50, HUNGRY",     // голод > 80 (приоритет 1)
            "50, 19, 50, SLEEPY",     // энергия < 20 (приоритет 2)
            "50, 50, 19, SAD",        // радость < 20 (приоритет 3)
            "50, 50, 50, HAPPY",      // повтор, чтобы убедиться
            "81, 10, 10, HUNGRY",     // голод важнее усталости и грусти
            "50, 10, 10, SLEEPY",     // усталость важнее грусти
            "50, 50, 10, SAD",        // только грусть
            "80, 50, 50, HAPPY",      // ровно 80 — ещё не голоден
            "50, 20, 50, HAPPY",      // ровно 20 — ещё не спит
            "50, 50, 20, HAPPY",      // ровно 20 — ещё не грустит
    })
    void getMood_alivePet_returnsCorrectMood(int hunger, int energy, int happiness, PetMood expected) {
        Pet pet = new Cat("Барсик", new PetStats(hunger, energy, happiness));
        assertEquals(expected, pet.getMood());
    }

    @Test
    void deadMood() {
        Pet p = new Cat("Test", new PetStats(100, 50, 50));
        p.tick();                                     // умер
        assertEquals(PetMood.DEAD, p.getMood());
    }

    @Test
    void feedTest() {
        int hunger = 50, energy = 50, happines = 50;
        Pet p = new Cat("Test", new PetStats(hunger, energy, happines));
        p.feed();
        assertEquals(hunger - 20, p.getStats().getHunger());
        assertEquals(energy + 5, p.getStats().getEnergy());
        assertEquals(happines, p.getStats().getHappiness());
    }
    @Test
    void deadFeedTest() {
        int hunger = 50, energy = 0, happines = 50;
        Pet p = new Cat("Test", new PetStats(hunger, energy, happines));
        p.tick();//питомец мертв
        p.feed();
        assertEquals(hunger+2, p.getStats().getHunger());
        assertEquals(energy-1, p.getStats().getEnergy());
        assertEquals(happines, p.getStats().getHappiness());
    }

}
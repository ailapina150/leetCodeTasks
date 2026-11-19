package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SubStringTest {

    @Test
    @DisplayName("Tests for 1 method: abcabcbb → 3")
    void LongestSubstringTest1() {
        assertEquals(3, SubString.lengthOfLongestSubstring("abcabcbb"));
    }

    @Test
    @DisplayName("Tests for 1 method: bbbbb → 1")
    void LongestSubstringTest2() {
        assertEquals(1, SubString.lengthOfLongestSubstring("bbbbb"));
    }

    @Test
    @DisplayName("Tests for 1 method: pwwkew → 3")
    void LongestSubstringTest3() {
        assertEquals(3, SubString.lengthOfLongestSubstring("pwwkew"));
    }

    @Test
    @DisplayName("Tests for 1 method: abcd → 4")
    void LongestSubstringTest4() {
        assertEquals(4, SubString.lengthOfLongestSubstring("abcd"));
    }

    @ParameterizedTest(name = "\"{0}\" → 1")
    @ValueSource(strings = {"a", "aa", "aaa", "aaaa", "aaaaaaaaaa", "zzzzzzzz"})
    @DisplayName("Все символы одинаковые → 1")
    void allSame(String input) {
        assertEquals(1, SubString.lengthOfLongestSubstring(input));
    }

    @ParameterizedTest(name = "\"{0}\" → {1}")
    @CsvSource({
            "abcabcbb, 3",
            "bbbbb, 1",
            "pwwkew, 3",
            "abcd, 4"
    })
    @DisplayName("Tests for method #2 ")
    void LongestSubstring1Test(String input, int expected) {
        assertEquals(expected, SubString.lengthOfLongestSubstring1(input));
    }

    @ParameterizedTest(name = "\"{0}\" → {1}")
    @CsvSource({
            "абвгд,     5",    // кириллица, все уникальны
            "абва,      3",    // "бва" или "абв"
            "привет,    6",    // все уникальны
            "日本語,     3",    // CJK
            "😀😁😂,      3"     // эмодзи (⚠️ если реализация через char — сломается!)
    })
    @DisplayName("Unicode-символы")
    void unicodeStrings(String input, int expected) {
        assertEquals(expected, SubString.lengthOfLongestSubstring(input));
    }

    @Test
    @DisplayName("Строка из 10 000 символов")
    void longUniqueString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10_000; i++) {
            sb.append((char) ('a' + (i % 26)));
        }
        // Каждые 26 символов повтор → максимальное окно = 26
        assertEquals(26, SubString.lengthOfLongestSubstring(sb.toString()));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "a", "ab", "abcabcbb", "pwwkew", "zzzz", "abcdef"})
    @DisplayName("Инвариант: 0 ≤ результат ≤ n")
    void resultWithinBounds(String input) {
        int result = SubString.lengthOfLongestSubstring(input);
        assertTrue(result >= 0, "Результат не может быть отрицательным");
        assertTrue(result <= input.length(), "Результат не может превышать длину строки");
    }
}
package org.example;

// 2, "abc"
// 3, "def"
// 4, "ghi"
// 5, "jkl"
// 6, "mno"
// 7, "pqrs"
// 8, "tuv"
// 9, "wxyz"

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LettersOfPhone {

    static void main() {
        System.out.println(Arrays.toString(getLetters(23)));//["ad","ae","af","bd","be","bf","cd","ce","cf"]
        System.out.println(Arrays.toString(getLetters(234)));//[[adg, adh, adi, aeg, aeh, aei, afg, afh, afi, bdg, bdh, bdi, beg, beh, bei, bfg, bfh, bfi, cdg, cdh, cdi, ceg, ceh, cei, cfg, cfh, cfi]
        System.out.println(Arrays.toString(getLetters(2)));//["a","b","c"]

        System.out.println(generate(100));
        System.out.println(generate(23));//["ad","ae","af","bd","be","bf","cd","ce","cf"]
        System.out.println(generate(234));//[[adg, adh, adi, aeg, aeh, aei, afg, afh, afi, bdg, bdh, bdi, beg, beh, bei, bfg, bfh, bfi, cdg, cdh, cdi, ceg, ceh, cei, cfg, cfh, cfi]
        System.out.println(generate(2));//["a","b","c"]
    }

    public static String[] getLetters(int num) {
        String s = String.valueOf(num);
        List<String> strings = new ArrayList<>();
        for (char c : s.toCharArray()) {
            String letters = getButtonLetters(c - '0');
            if (!letters.isEmpty()) strings.add(letters);
        }
        if (strings.isEmpty()) return new String[0];

        int n = 1;
        for (String t : strings) n *= t.length();

        String[] result = new String[n];
        for (int i = 0; i < n; i++) {
            StringBuilder sb = new StringBuilder();
            int idx = i;
            for (int j = strings.size() - 1; j >= 0; j--) {
                String letters = strings.get(j);
                sb.append(letters.charAt(idx % letters.length()));
                idx /= letters.length();
            }
            result[i] = sb.reverse().toString();
        }
        return result;
    }

    private static String getButtonLetters(int num) {
        return switch (num) {
            case 2 -> "abc";
            case 3 -> "def";
            case 4 -> "ghi";
            case 5 -> "jkl";
            case 6 -> "mno";
            case 7 -> "pqrs";
            case 8 -> "tuv";
            case 9 -> "wxyz";
            default -> "";
        };
    }

    //-----------спсоб 2
    public static List<String> generate(int num) {
        List<String> buttons = getListButtonLetters(num);
        if (buttons.isEmpty()) return List.of();
        List<String> result = new ArrayList<>();
        int[] indexes = new int[buttons.size()];//количество букв в слове = количетву кнопок
        while (indexes[0] != buttons.getFirst().length()) { // пока не переполнится
            result.add(makeWord(indexes, buttons));
            //ищем индекс который можно увеличиить
            int j = buttons.size() - 1;
            for (; j > 0 && indexes[j] == buttons.get(j).length() - 1; j--) {
                indexes[j] = 0;//все что меньше этого индекса возвращам на нальную позицию
            }
            // увеличиваем индекс
            indexes[j]++;
        }
        return result;
    }

    private static String makeWord(int[] indexes, List<String> listButtonLetters) {
        StringBuilder sb = new StringBuilder(indexes.length);
        for (int i = 0; i < indexes.length; i++) {
            sb.append(listButtonLetters.get(i).charAt(indexes[i]));
        }
        return sb.toString();
    }

    private static List<String> getListButtonLetters(int num) {
        String stringOfNum = String.valueOf(num);
        List<String> list = new ArrayList<>();
        for (int i = 0; i < stringOfNum.length(); i++) {
            String letters = getButtonLetters(stringOfNum.charAt(i) - '0');
            if (!letters.isEmpty()) list.add(letters);
        }
        return list;
    }

}

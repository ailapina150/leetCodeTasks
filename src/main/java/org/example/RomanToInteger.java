package org.example;


public class RomanToInteger {

    static void main() {
        System.out.println(romanToInt("III"));//3
        System.out.println(romanToInt("LVIII"));//58
        System.out.println(romanToInt("MCMXCIV"));// 1994
    }

    private static int romanToInt(String s) {
        int result = 0;
        int prev = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            int cur = valueOf(s.charAt(i));
            result += (cur < prev) ? -cur : cur;
            prev = cur;
        }
        return result;
    }

    private static int valueOf(char c) {
        return switch (c) {
            case 'I' -> 1;
            case 'V' -> 5;
            case 'X' -> 10;
            case 'L' -> 50;
            case 'C' -> 100;
            case 'D' -> 500;
            case 'M' -> 1000;
            default -> throw new IllegalArgumentException("Invalid Roman char: " + c);
        };
    }
}

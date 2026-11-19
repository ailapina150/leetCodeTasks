package org.example;

public class IntegerToRoman1 {
    private static final int[] VALUES  = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] ROMAN = {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};

    static void main() {
        System.out.println(intToRoman(3749));//"MMMDCCXLIX"
        System.out.println(intToRoman(58));//"LVIII"
        System.out.println(intToRoman(1994));// "MCMXCIV"
    }
    public static String intToRoman(int num) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < VALUES.length; i++) {
            while (num >= VALUES[i]) {
                sb.append(ROMAN[i]);
                num -= VALUES[i];
            }
        }
        return sb.toString();
    }
}

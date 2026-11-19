package org.example;

//I	1
//V	5
//X	10
//L	50
//C	100
//D	500
//M	1000

public class IntegerToRoman {
    record Roman(int number, Character simbol) {
    }

    private static final Roman[] TABLE = new Roman[]{
            new Roman(1, 'I'),
            new Roman(5, 'V'),
            new Roman(10, 'X'),
            new Roman(50, 'L'),
            new Roman(100, 'C'),
            new Roman(500, 'D'),
            new Roman(1000, 'M'),
    };

    static void main() {
        System.out.println(intToRoman(3749));//"MMMDCCXLIX"
        System.out.println(intToRoman(58));//"LVIII"
        System.out.println(intToRoman(1994));// "MCMXCIV"
    }

    public static String intToRoman(int num) {
        StringBuilder s = new StringBuilder();
        for (int i = TABLE.length - 1; i >= 0; i -= 2) {
            int n = num / TABLE[i].number;
            if (n < 4 || i == TABLE.length - 1) {
                s.repeat(String.valueOf(TABLE[i].simbol), Math.max(0, n));
            } else if (n == 4) {
                s.append(TABLE[i].simbol).append(TABLE[i + 1].simbol);
            } else if(n<9){
                s.append(TABLE[i+1].simbol);
                s.repeat(String.valueOf(TABLE[i].simbol), n - 5);
            }else{
                s.append(TABLE[i].simbol).append(TABLE[i+2].simbol);
            }
                num -= n * TABLE[i].number;
        }
        return s.toString();
    }
}

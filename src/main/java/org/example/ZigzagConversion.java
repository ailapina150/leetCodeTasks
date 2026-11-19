package org.example;

//Med
//The string "PAYPALISHIRING" is written in a zigzag pattern on a given number of rows like this:
// (you may want to display this pattern in a fixed font for better legibility)

//P   A   H   N
//A P L S I I G
//Y   I   R

//P     I    N
//A   L S  I G
//Y A   H R
//P     I
public class ZigzagConversion {
    static void main() {
        System.out.println(convert("PAYPALISHIRING", 3)); //"PAHNAPLSIIGYIR"
        System.out.println(convert("PAYPALISHIRING", 4)); //"PINALSIGYAHRPI"
        System.out.println(convert("A", 1));//"A"
    }

    private static String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) return s;
        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }
        boolean goingDown = true;
        int i = 0;
        for (char c : s.toCharArray()) {
            rows[i].append(c);
            if (i == numRows - 1) {
                goingDown = false;
            } else if (i == 0) {
                goingDown = true;
            }
            i += goingDown ? 1 : -1;
        }
        return joinRows(rows);
    }

    private static String joinRows(StringBuilder[] rows) {
        StringBuilder result = new StringBuilder();
        for (StringBuilder stringBuilder : rows) {
            result.append(stringBuilder);
        }
        return result.toString();
    }
}

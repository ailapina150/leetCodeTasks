package org.example;

import java.util.ArrayList;
import java.util.List;

public class GenerateParentheses {
    static void main() {
        System.out.println(generate2(1));//["()"];
        System.out.println(generate2(2));//["(())","()()"];
        System.out.println(generate2(3));// ["((()))","(()())","(())()","()(())","()()()"]
        System.out.println(generate2(4));//[(((()))), ((()())), ((())()), ((()))(), (()(())), (()()()), (()())(), (())(()), (())()(), ()((())), ()(()()), ()(())(), ()()(()), ()()()()]
    }

    static List<String> generate(int count) {
        List<String> result = new ArrayList<>();
        if (count <= 0) return result;
        int[] openPositions = new int[count]; //хранит позиции открытых скобок
        int i = 0;
        while (openPositions[0] <= count) {
            makeIncreaseFromPosition(openPositions, count, i);
            String s = makeParentheses(openPositions);
            if (check((s))) result.add(s);
            // ищем число которое можно увеличить
            i = count - 1;
            while (i > 0 && openPositions[i] == count + i) {
                i--;
            }
            // увеличиваем
            openPositions[i]++;
        }
        return result;
    }

    static private void makeIncreaseFromPosition(int[] openPositions, int count, int position) {
        for (int j = position + 1; j < count; j++) {
            openPositions[j] = openPositions[j - 1] + 1;
        }
    }

    static private String makeParentheses(int[] openPositions) {
        StringBuilder result = new StringBuilder();
        for (int i = 0, j = 0; i < openPositions.length * 2; i++) {
            if (i == openPositions[j]) {
                result.append('(');
                if (j < openPositions.length - 1) {
                    j++;
                }
            } else {
                result.append(')');
            }
        }
        return result.toString();
    }

    static private boolean check(String parentheses) {
        int open = 0;
        for (int i = 0; i < parentheses.length(); i++) {
            if (parentheses.charAt(i) == '(') {
                open++;
            } else {
                open--;
            }
            if (open < 0) return false;
        }
        return true;
    }
    //-------------------- Способ 2 быстрее------------------

    static List<String> generate1(int count) {
        List<String> result = new ArrayList<>();
        if (count <= 0) return result;
        int[] openPositions = new int[count];//хранит позиции открытых скобок
        int i = 0;
        while (openPositions[0] <= count) {
            makeIncreaseFromPosition(openPositions, count, i);
            String s = makeCorrectParentheses(openPositions);
            if (!s.isEmpty()) result.add(s);
            // ищем число которое можно увеличить
            i = count - 1;
            while (i > 0 && openPositions[i] == count + i) {
                i--;
            }
            // увеличиваем
            openPositions[i]++;
        }
        return result;
    }


    static private String makeCorrectParentheses(int[] openPositions) {
        StringBuilder result = new StringBuilder();
        int open = 0;
        for (int i = 0, j = 0; i < openPositions.length * 2; i++) {
            if (i == openPositions[j]) { // позиция открывашки
                result.append('(');
                open++;
                if (j < openPositions.length - 1) {
                    j++;
                }
            } else {
                result.append(')');
                open--;
                if (open < 0) return "";
            }
        }
        return result.toString();
    }

    // способ 3----- оптимальный
    static List<String> generate2(int count) {
        List<String> result = new ArrayList<>();
        if (count <= 0) return result;
        int[] openPositions = new int[count];//хранит позиции открытых скобок
        int i = 0;
        while (openPositions[0] <= 0) {
            makeIncreaseFromPosition(openPositions, count, i);
            result.add(makeParentheses(openPositions));
            // ищем число которое можно увеличить
            i = count - 1;
            while (i > 0 && openPositions[i] == i * 2) {
                i--;
            }
            // увеличиваем
            openPositions[i]++;
        }
        return result;
    }

}

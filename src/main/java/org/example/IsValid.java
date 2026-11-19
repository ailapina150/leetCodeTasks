package org.example;

import java.io.IOException;

public class IsValid {
    public static final String OPEN_BRACKETS = "{[(";
    public static final String CLOSE_BRACKETS = "}])";

    static void main() throws IOException {
        System.out.println(isValid("()"));//true
        System.out.println(isValid("()[]{}"));//true
        System.out.println(isValid("(]"));//false
        System.out.println(isValid("([])"));//true
        System.out.println(isValid("([)]"));//false
        System.out.println(isValid("(["));//false
    }

    public static boolean isValid(String s) throws IOException {
        StringBuilder openStack = new StringBuilder();
        for (char c: s.toCharArray()) {
            if (OPEN_BRACKETS.indexOf(c)>=0) {
                openStack.append(c);
            } else if (CLOSE_BRACKETS.indexOf(c)>=0) {
                if (openStack.isEmpty()) return false;
                char lastOpen = openStack.charAt(openStack.length() - 1);
                if (!isPair(lastOpen, c)) return false;
                openStack.deleteCharAt(openStack.length() - 1);
            } else {
                throw new IOException(" Not a bracket");
            }
        }
        return openStack.isEmpty();
    }

    private static boolean isPair(char open,char close) {
        return switch (open) {
            case '{' -> close == '}';
            case '(' -> close == ')';
            case '[' -> close == ']';
            default -> false;
        };
    }
}

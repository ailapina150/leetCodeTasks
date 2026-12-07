package org.example;

import java.util.HashSet;
import java.util.Set;

//Med
// Дана строка s, найди длину самой длинной подстроки без повторяющихся символов.
public class SubString {
    static void main() {
        System.out.println(lengthOfLongestSubstring("abcabcbb"));//3
        System.out.println(lengthOfLongestSubstring("bbbbb"));//1
        System.out.println(lengthOfLongestSubstring("pwwkew"));//3
        System.out.println(lengthOfLongestSubstring("abcd"));//4
    }

    //сложность O(n⁴)
    public static int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        for (int i = 0; i < s.length(); i++) {
            for (int j = s.length(); j > i; j--) {
                String sub = s.substring(i, j);
                int length = sub.length();
                if (length > maxLength && !haveRepeatingCharacters(sub)) {
                    maxLength = length;
                }
            }
        }
        Math.abs(-2);
        return maxLength;
    }

    private static boolean haveRepeatingCharacters(String s) {
        for (int i = 0; i < s.length(); i++) {
            for (int j = s.length() - 1; j > i; j--) {
                if (s.charAt(i) == s.charAt(j)) return true;
            }
        }
        return false;
    }

    //способ 2 - скользящее окно
    public static int lengthOfLongestSubstring1(String s) {
        Set<Character> window = new HashSet<>();
        int maxLen = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            while (window.contains(c)) {        // сжимаем окно, пока повтор внутри
                window.remove(s.charAt(left));
                left++;
            }
            window.add(c);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}


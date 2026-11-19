package org.example;
//Medium
//Given a string s, return the longest palindromic substring in s
public class LongestPalindrom {
    static void main() {
        System.out.println(longestPalindrom("babad"));//bab
        System.out.println(longestPalindrom("cbbd"));//bb
    }

    public static String longestPalindrom(String s) {
        String palindrom = "";
        for (int i = 0; i < s.length(); i++) {
            for (int j = s.length() - 1; j > i; j--) {
                String sub = s.substring(i, j);
                if (sub.length() > palindrom.length() && isPalindrom(sub)) {
                    palindrom = sub;
                }
            }
        }
        return palindrom;
    }

    private static boolean isPalindrom(String s) {
        for (int i = 0, j = s.length() - 1; i < j; i++, j--) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
        }
        return true;
    }
}

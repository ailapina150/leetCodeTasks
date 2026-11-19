package org.example;

public class LongestPrefix {
    static void main() {
        System.out.println(getLongestPrefix1(new String[]{"flower", "flow", "flight"}));//"fl"
        System.out.println(getLongestPrefix1(new String[]{"dog", "racecar", "car"}));//""
    }

    static String getLongestPrefix(String[] s) {
        if (s.length == 1) return s[0];
        String totalPrefix = "";
        for (int i = 0; i < s.length - 1; i++) {
            String prefix = getPrefix(s[i], s[i + 1]);
            if (i == 0 || prefix.length() < totalPrefix.length()) {
                totalPrefix = prefix;
            }
        }
        return totalPrefix;
    }

    static String getPrefix(String s, String s1) {
        int i = 0;
        for (; i < s.length() && i < s1.length(); i++) {
            if (s.charAt(i) != s1.charAt(i)) break;
        }
        return s.substring(0, i);
    }
    //*********************************Способ 2**********************************************
    static String getLongestPrefix1(String[] strs) {
        if (strs == null || strs.length == 0) return "";

        for (int i = 0; i < strs[0].length(); i++) {
            char c = strs[0].charAt(i);
            for (int j = 1; j < strs.length; j++) {
                if (i >= strs[j].length() || strs[j].charAt(i) != c) {
                    return strs[0].substring(0, i);
                }
            }
        }
        return strs[0];
    }
}

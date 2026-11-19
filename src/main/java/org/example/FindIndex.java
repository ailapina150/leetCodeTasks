package org.example;

public class FindIndex {

    static void main() {
        System.out.println(find("sadbutsad", "sad"));//0
        System.out.println(find("leetcode", "leeto"));//-1
        System.out.println(find("aaab", "aab"));//1
        System.out.println(find("mississippi","issip"));//4
        System.out.println(find("abc",""));//0
    }
// способ1 O(n·m)
    static int find(String haystack, String needle) {
        if (needle.length() > haystack.length()) return -1;
        for (int i = 0; i <= haystack.length() - needle.length(); i++) {
            int n = 0;
            while ( n< needle.length() && haystack.charAt(i+n) == needle.charAt(n) ) {
                n++;
            }
            if (n == needle.length()) {
                return i ;
            }

        }
        return -1;
        // return haystack.indexOf(needle);
    }

}

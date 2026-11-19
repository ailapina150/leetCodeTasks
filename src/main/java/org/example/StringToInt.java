package org.example;

public class StringToInt {
    static private final int ZERO_CODE = 48;
    static private final int NINE_CODE = 57;

    static void main() {

        table();
        System.out.println(stringToInt("42"));//42
        System.out.println(stringToInt("-042"));//-42
        System.out.println(stringToInt("001337c0d3"));//1337
    }

    private static void table() {
        System.out.println("--------Table of codes-------");
        String s = "-0123456789";
        for (int i = 0; i < s.length(); i++) {
            int n = s.charAt(i);
            System.out.printf("%c = %d \n", s.charAt(i), n);

        }
        System.out.println("----------------------------");
    }

    private static int stringToInt(String s) {
        int num = 0;
        int[] arr = stringToArray(s);
        for (int i = 0; i < arr.length; i++) {
            num = (int) (num + arr[i] * Math.pow(10, arr.length - i - 1));
        }

        return num;
    }

    private static int[] stringToArray(String s) {
        s = s.trim();
        boolean minus = false;
        if (s.charAt(0) == '-') {
            minus = true;
            s = s.substring(1);
        }
        s = trimNotDigital(s);

        int[] rez = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            rez[i] = minus ? ZERO_CODE - s.charAt(i) : s.charAt(i) - ZERO_CODE;
        }
        return rez;
    }

    private static String trimNotDigital(String s) {
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)>NINE_CODE || s.charAt(i)<ZERO_CODE){
                return s.substring(0,i);
            }
        }
        return s;
    }
}

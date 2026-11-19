package org.example;

import java.util.Arrays;

public class AddNumbers {
    //Med.
    static void main() {
        System.out.println(Arrays.toString(addNumbers(new int[]{2, 4, 3}, new int[]{5, 6, 4})));//"[708]"
        System.out.println(Arrays.toString(addNumbers(new int[]{0}, new int[]{0})));//"[0]"
        System.out.println(Arrays.toString(addNumbers(new int[]{9,9,9,9,9,9,9}, new int[]{9,9,9,9})));//"[8,9,9,9,0,0,0,1]"
    }

    public static int[] addNumbers(int[] l1, int[] l2) {
        int num1 = madeNumberFromArray(l1);
        int num2 = madeNumberFromArray(l2);
        return madeArrayFromNumber(num1 + num2);
    }

    private static int madeNumberFromArray(int[] arr) {
        int num = arr[0];
        for (int i = 1; i < arr.length; i++) {
            num = (int) (num + arr[i] * Math.pow(10, i));
        }
        System.out.println(num);
        return num;
    }

    private static int[] madeArrayFromNumber(int num){
        int[] rez = new int[getCountOfPosition(num)];
        for (int i = 0; num > 0; num /= 10, i++) {
            rez[i] = num % 10;
        }
        return rez;
    }

    private static int getCountOfPosition(int num) {
        if( num ==0 ) return 1;
        int position = 0;
        for (; num > 0; num /= 10) position++;
        return position;
    }
}

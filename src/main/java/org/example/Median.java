package org.example;

import java.util.Arrays;

public class Median {
    static void main() {
        System.out.println(findMedianSortedArrays(new int[]{1, 3}, new int[]{2}));//2
        System.out.println(findMedianSortedArrays(new int[]{1, 2}, new int[]{3, 4}));//2.5
        System.out.println(findMedianSortedArrays(new int[]{5, 7, 8}, new int[]{1, 3, 9}));//6
    }

    public static double findMedianSortedArrays(int[] num1, int[] num2) {
        int[] num = mergeSortedArray(num1, num2);
        if (num.length % 2 == 0) {
            return ((num[num.length / 2] + num[num.length / 2 - 1]) / 2.0);
        } else {
            return num[num.length / 2];
        }
    }

    private static int[] mergeSortedArray(int[] num1, int[] num2) {
        int[] num = new int[num1.length + num2.length];
        boolean num1Ended = false, num2Ended = false;
        for (int k = 0, i = 0, j = 0; k < num1.length + num2.length; k++) {
            if ((num1[i] <= num2[j] && !num1Ended) || num2Ended){
                num[k] = num1[i];
                if (i < num1.length - 1) i++;
                else num1Ended = true;
            } else if (num2[j] <= num1[i] || num1Ended) {
                num[k] = num2[j];
                if (j < num2.length - 1) j++;
                else num2Ended = true;
            }
        }
        System.out.println(Arrays.toString(num));
        return num;
    }

}

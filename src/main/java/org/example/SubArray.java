package org.example;

import java.util.Arrays;

public class SubArray {
    static void main() {
        int[] first = {2, 8, 11};
        int[] second = first;
        int[] third = Arrays.copyOf(first, first.length);
        int[] forth = first.clone();
        second[2] = 25;
        third[2]=40;
        forth[0]=50;
        int[] fifth= {2, 8, 25};
        System.out.println(Arrays.equals(first,fifth));
        System.out.println(fifth.equals(fifth));

        System.out.println(first);
        System.out.println(Arrays.toString(first));
        System.out.println(Arrays.toString(second));
        System.out.println(Arrays.toString(third));
        System.out.println(Arrays.toString(forth));
        int[][] twoD = new int[2][];
        twoD[0] = new int[]{1, 2};
        twoD[1] = new int[]{3, 4};
        int[][]twoDRef = twoD;
        int[][]twoDCopy = Arrays.copyOf(twoD,twoD.length);
        int[][]twoDClone = twoD.clone();
        twoDClone [0][0]= 6;
        twoDCopy [1][1]= 5;
        System.out.println(Arrays.toString(twoD ));// [[I@251a69d7, [I@7344699f]
        System.out.println(Arrays.deepToString(twoD ));
        System.out.println(Arrays.deepToString(twoDRef));
        System.out.println(Arrays.deepToString(twoDCopy));
        System.out.println(Arrays.deepToString(twoDClone));



        System.out.println(twoDRef==twoD);
        System.out.println(twoDRef.equals(twoD));
        System.out.println(Arrays.equals(twoD,twoDRef));
        System.out.println(Arrays.equals(twoD,twoDRef));


        System.out.println("clone Array");
        System.out.println(twoDClone==twoD);
        System.out.println(twoDRef.equals(twoDClone));
        System.out.println(Arrays.equals(twoD,twoDClone));
        System.out.println(Arrays.deepEquals(twoD,twoDClone));

        System.out.println("copy Array");
        System.out.println(twoDCopy==twoD);
        System.out.println(twoDRef.equals(twoDCopy));
        System.out.println(Arrays.equals(twoD,twoDCopy));
        System.out.println(Arrays.deepEquals(twoD,twoDCopy));

        String[] firstString = {"2", "8", "11"};
        String[] secondString = firstString;
        String[] thirdString = Arrays.copyOf(firstString, firstString.length);
        String[] forthString = firstString.clone();
        secondString[2] = "25";
        thirdString[2]="40";
        forthString[0]="50";
        System.out.println(Arrays.toString(first));
        System.out.println(Arrays.toString(second));
        System.out.println(Arrays.toString(third));
        System.out.println(Arrays.toString(forth));



        System.out.println(maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));//6
        System.out.println(maxSubArray(new int[]{1}));//1
        System.out.println(maxSubArray(new int[]{5, 4, -1, 7, 8}));//23
    }

    private static int maxSubArray(int[] nums) {
        int maxSum = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = nums.length - 1; j >= i; j--) {
                int sum = getArraySum(nums, i, j);
                if (sum > maxSum) {
                    maxSum = sum;
                }
            }
        }
        return maxSum;
    }

    private static int getArraySum(int[] nums, int start, int finish) {
        int sum = 0;
        for (int i = start; i <= finish; i++) {
            sum += nums[i];
        }
        return sum;
    }
}

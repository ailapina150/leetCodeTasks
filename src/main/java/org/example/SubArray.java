package org.example;

public class SubArray {
    static void main() {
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

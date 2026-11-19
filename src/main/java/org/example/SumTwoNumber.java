package org.example;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

//Easy
//Вам дан массив целых чисел nums и целое число target.
// Верните индексы двух чисел, которые в сумме дают target.
public class SumTwoNumber {
    static void main() {
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));
        System.out.println(Arrays.toString(twoSum(new int[]{3, 2, 4}, 6)));
        System.out.println(Arrays.toString(twoSum(new int[]{3, 3}, 6)));
    }

    // способ 1  О(n^2)
    private static int[] twoSum(int[] nums, int target) {
        if (nums == null || nums.length < 2) {
            return new int[]{-1, -1};
        }
        for (int i = 0; i < nums.length; i++) {
            for (int j = nums.length - 1; j > i; j--) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }
    // способ2 О(n) оптимальный
    private static int[] twoSum1(int[] nums, int target) {
        if (nums == null || nums.length < 2) {
            return new int[]{-1, -1};
        }
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            Integer idx = seen.get(need);
            if (idx != null) {
                return new int[]{idx, i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }
}

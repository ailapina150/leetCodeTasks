package org.example;

import java.util.*;

//Med
//Вам дан массив целых чисел nums .
// Верните индексы трех чисел, которые в сумме дают 0.
public class SumThreeNumber {
    static void main() {
        //System.out.println((threeSum2(new int[]{-1, 0, 1, 2, -1, -4})));//[[-1,-1,2],[-1,0,1]]
        //System.out.println((threeSum2(new int[]{0, 1, 1})));//[]
        //System.out.println((threeSum2(new int[]{0, 0, 0})));//[[0, 0, 0]]
        //System.out.println(threeSum2(new int[]{1, 2, -3, 100, 200, 300}));//[[-3, 1, 2]]

        System.out.println(nSum(new int[]{-1, 0, 1, 2, -1, -4},3,0));//[[-1,-1,2],[-1,0,1]]
        System.out.println((nSum(new int[]{0, 1, 1},3,0)));//[]
        System.out.println((nSum(new int[]{0, 0, 0}, 3,0)));//[[0, 0, 0]]
        System.out.println(nSum(new int[]{1, 2, -3, 100, 200, 300},3,0));//[[-3, 1, 2]]
        System.out.println(nSum(new int[]{1,0,-1,0,-2,2},4,0));//[[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
        System.out.println(nSum(new int[]{2,2,2,2,2},4,8));//[[2,2,2,2]]
    }

    // способ1 сложность О(n^3)
    public static Set<List<Integer>> threeSum1(int[] nums) {
        Set<List<Integer>> result = new HashSet<>();
        if (nums == null || nums.length < 3) return result;
        int n = nums.length;
        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                for (int k = j + 1; k < n; k++) {
                    if (nums[i] + nums[j] + nums[k] == 0) {
                        List<Integer> triple = new ArrayList<>(List.of(nums[i], nums[j], nums[k]));
                        triple.sort(null);
                        result.add(triple);
                    }
                }
            }
        }
        return result;
    }

    // способ 2 сложность О(n^2) оптимально
    public static List<List<Integer>> threeSum2(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length < 3) return result;
        Arrays.sort(nums);
        int n = nums.length;

        for (int i = 0; i < n - 2; i++) {
            if (nums[i] > 0) break;
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int left = i + 1;
            int right = n - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    List<Integer> triple = new ArrayList<>(List.of(nums[i], nums[left], nums[right]));
                    result.add(triple);
                    left++;
                    right--;
                } else if (sum > 0) {
                    right--;
                } else {
                    left++;
                }
            }
        }
        return result;
    }


    //способ 3 сложность О(n^n)?
    public static Set<List<Integer>> nSum(int[] nums, int n, int target) {
        Set<List<Integer>> result = new HashSet<>();
        if (n <= 0 || nums == null || nums.length < n) return result;
        int[] indexes = new int[n];
        int i = 0;
        while (indexes[0] <= maxValue(0, nums.length,n)) { // пока нет переполнения
            makeIncreaseFromPosition(indexes, i);
            if (isTargetSum(indexes, nums,target)) addToResult(result, indexes, nums);
            i = n - 1;
            for (; i > 0 && indexes[i] == maxValue(i, nums.length, n); i--) {
                indexes[i] = 0;
            }
            indexes[i]++;
        }
        return result;
    }

    private static int maxValue(int i, int length, int n) {
        return length - n + i;
    }

    private static void makeIncreaseFromPosition(int[] indexes, int pos) {
        for (int i = pos + 1; i < indexes.length; i++) {
            indexes[i] = indexes[i - 1] + 1;
        }
    }

    private static boolean isTargetSum(int[] combination, int[] nums, int target) {
        int sum = 0;
        for (int i : combination) {
            sum += nums[i];
        }
        return sum == target;
    }

    private static void addToResult(Set<List<Integer>> result, int[] indexes, int[] nums) {
        List<Integer> list = new ArrayList<>();
        for (int i : indexes) {
            list.add(nums[i]);
        }
        list.sort(Comparator.comparingInt(i -> i));
        result.add(list);
    }
}

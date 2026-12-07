package org.example;

import java.util.Arrays;


public class NextPermutation {
    void main() {

        int[] nums = new int[]{1, 2, 3};
        nextPermutation(nums);
        System.out.println(Arrays.toString(nums));//[1,3,2]
        int[] nums1 = new int[]{3, 2, 1};
        nextPermutation(nums1);
        System.out.println(Arrays.toString(nums1));//[1,2,3]
        int[] nums2 = new int[]{1, 1, 5};
        nextPermutation(nums2);
        System.out.println(Arrays.toString(nums2));//[1,5,1]
        int[] nums3 = new int[]{1, 1, 5, 4};
        nextPermutation(nums3);
        System.out.println(Arrays.toString(nums3));//[1, 4, 1, 5]
    }

    void nextPermutation(int[] nums) {
        if (nums.length < 2) return;
        int i1 = 0, i2 = 0;
        boolean isFind = false;
        for (int i = nums.length - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                i1 = i;
                i2 = i + 1;
                isFind = true;
                break;
            }
        }
        if (isFind) {
            for (int i = i2; i < nums.length; i++) {
                if (nums[i] < nums[i2]) {
                    i2 = i;
                }
            }

        } else {
            for (int i = 0; i < nums.length / 2; i++) {
                swap(nums, i, nums.length - i - 1);
            }
        }
    }

    private void swap(int[] nums, int i1, int i2) {
        int n = nums[i1];
        nums[i1] = nums[i2];
        nums[i2] = n;

    }
}

package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RemoveDuplicates {

    static void main() {
        System.out.println(Arrays.toString(remove(new int[]{1, 1, 2})));//321
        System.out.println(Arrays.toString(remove(new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4})));//321
    }
    //способ 1
    static int[] remove1(int[] nums){
        if(nums.length <2) return  nums;
        List<Integer> list = new ArrayList<>();
        list.add(nums[0]);
        for(int i=1; i<nums.length; i++){
            if(nums[i-1]!=nums[i]){
                list.add(nums[i]);
            }
        }
        int[] result = new int[list.size()];
        for(int i=0; i<list.size(); i++){
            result[i] = list.get(i);
        }
     return result;
    }

    // способ 2 оптимальный
    static int[] remove(int[] nums) {
        if (nums.length < 2) return nums;
        int k = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[k - 1]) {
                nums[k++] = nums[i];
            }
        }
        return Arrays.copyOf(nums, k);
    }
}

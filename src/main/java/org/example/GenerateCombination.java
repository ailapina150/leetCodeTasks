package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GenerateCombination {
    static void main() {
        // System.out.println(generate(1, 1));//[[0], [1]]
        //System.out.println(generate(2, 3));//[[0, 0], [0, 1], [0, 2], [0, 3], [1, 0], [1, 1], [1, 2], [1, 3], [2, 0], [2, 1], [2, 2], [2, 3], [3, 0], [3, 1], [3, 2], [3, 3]]
        // System.out.println(generate(3, 5));//[[0, 0, 0], [0, 0, 1], [0, 0, 2], [0, 0, 3], [0, 0, 4], [0, 0, 5], [0, 1, 0], [0, 1, 1], [0, 1, 2], [0, 1, 3], [0, 1, 4], [0, 1, 5], [0, 2, 0], [0, 2, 1], [0, 2, 2], [0, 2, 3], [0, 2, 4], [0, 2, 5], [0, 3, 0], [0, 3, 1], [0, 3, 2], [0, 3, 3], [0, 3, 4], [0, 3, 5], [0, 4, 0], [0, 4, 1], [0, 4, 2], [0, 4, 3], [0, 4, 4], [0, 4, 5], [0, 5, 0], [0, 5, 1], [0, 5, 2], [0, 5, 3], [0, 5, 4], [0, 5, 5], [1, 0, 0], [1, 0, 1], [1, 0, 2], [1, 0, 3], [1, 0, 4], [1, 0, 5], [1, 1, 0], [1, 1, 1], [1, 1, 2], [1, 1, 3], [1, 1, 4], [1, 1, 5], [1, 2, 0], [1, 2, 1], [1, 2, 2], [1, 2, 3], [1, 2, 4], [1, 2, 5], [1, 3, 0], [1, 3, 1], [1, 3, 2], [1, 3, 3], [1, 3, 4], [1, 3, 5], [1, 4, 0], [1, 4, 1], [1, 4, 2], [1, 4, 3], [1, 4, 4], [1, 4, 5], [1, 5, 0], [1, 5, 1], [1, 5, 2], [1, 5, 3], [1, 5, 4], [1, 5, 5], [2, 0, 0], [2, 0, 1], [2, 0, 2], [2, 0, 3], [2, 0, 4], [2, 0, 5], [2, 1, 0], [2, 1, 1], [2, 1, 2], [2, 1, 3], [2, 1, 4], [2, 1, 5], [2, 2, 0], [2, 2, 1], [2, 2, 2], [2, 2, 3], [2, 2, 4], [2, 2, 5], [2, 3, 0], [2, 3, 1], [2, 3, 2], [2, 3, 3], [2, 3, 4], [2, 3, 5], [2, 4, 0], [2, 4, 1], [2, 4, 2], [2, 4, 3], [2, 4, 4], [2, 4, 5], [2, 5, 0], [2, 5, 1], [2, 5, 2], [2, 5, 3], [2, 5, 4], [2, 5, 5], [3, 0, 0], [3, 0, 1], [3, 0, 2], [3, 0, 3], [3, 0, 4], [3, 0, 5], [3, 1, 0], [3, 1, 1], [3, 1, 2], [3, 1, 3], [3, 1, 4], [3, 1, 5], [3, 2, 0], [3, 2, 1], [3, 2, 2], [3, 2, 3], [3, 2, 4], [3, 2, 5], [3, 3, 0], [3, 3, 1], [3, 3, 2], [3, 3, 3], [3, 3, 4], [3, 3, 5], [3, 4, 0], [3, 4, 1], [3, 4, 2], [3, 4, 3], [3, 4, 4], [3, 4, 5], [3, 5, 0], [3, 5, 1], [3, 5, 2], [3, 5, 3], [3, 5, 4], [3, 5, 5], [4, 0, 0], [4, 0, 1], [4, 0, 2], [4, 0, 3], [4, 0, 4], [4, 0, 5], [4, 1, 0], [4, 1, 1], [4, 1, 2], [4, 1, 3], [4, 1, 4], [4, 1, 5], [4, 2, 0], [4, 2, 1], [4, 2, 2], [4, 2, 3], [4, 2, 4], [4, 2, 5], [4, 3, 0], [4, 3, 1], [4, 3, 2], [4, 3, 3], [4, 3, 4], [4, 3, 5], [4, 4, 0], [4, 4, 1], [4, 4, 2], [4, 4, 3], [4, 4, 4], [4, 4, 5], [4, 5, 0], [4, 5, 1], [4, 5, 2], [4, 5, 3], [4, 5, 4], [4, 5, 5], [5, 0, 0], [5, 0, 1], [5, 0, 2], [5, 0, 3], [5, 0, 4], [5, 0, 5], [5, 1, 0], [5, 1, 1], [5, 1, 2], [5, 1, 3], [5, 1, 4], [5, 1, 5], [5, 2, 0], [5, 2, 1], [5, 2, 2], [5, 2, 3], [5, 2, 4], [5, 2, 5], [5, 3, 0], [5, 3, 1], [5, 3, 2], [5, 3, 3], [5, 3, 4], [5, 3, 5], [5, 4, 0], [5, 4, 1], [5, 4, 2], [5, 4, 3], [5, 4, 4], [5, 4, 5], [5, 5, 0], [5, 5, 1], [5, 5, 2], [5, 5, 3], [5, 5, 4], [5, 5, 5]]

        System.out.println(generateUnique(1, 1));
        System.out.println(generateUnique2(1, 1));//[[0], [1]]
        System.out.println(generateUnique(2, 3));
        System.out.println(generateUnique2(2, 3));//[[0, 1], [0, 2], [0, 3], [1, 2], [1, 3], [2, 3]]
        System.out.println(generateUnique(3, 5));
        System.out.println(generateUnique2(3, 5));//[[0, 1, 2], [0, 1, 3], [0, 1, 4], [0, 1, 5], [0, 2, 3], [0, 2, 4], [0, 2, 5], [0, 3, 4], [0, 3, 5], [0, 4, 5], [1, 2, 3], [1, 2, 4], [1, 2, 5], [1, 3, 4], [1, 3, 5], [1, 4, 5], [2, 3, 4], [2, 3, 5], [2, 4, 5], [3, 4, 5]]

    }

    static List<String> generate(int count, int max) {
        List<String> result = new ArrayList<>();
        if (count <= 0) return result;
        int[] nums = new int[count];
        while (nums[0] <= max) {// пока не переполнится, т.е num[0]!= max+1
            result.add(Arrays.toString(nums));
            // ищем число которое можно увеличить
            int i = count - 1;
            for (; i > 0 && nums[i] == max; i--) {
                nums[i] = 0;//  все числа до этого числа 0
            }
            // увеличиваем
            nums[i]++;
        }
        return result;
    }


    static List<String> generateUnique(int count, int max) {
        List<String> result = new ArrayList<>();
        if (count <= 0 || count > max + 1) return result;
        int[] nums = new int[count];
        while (nums[0] <= max) {
            if (checkIncrease(nums)) {
                result.add(Arrays.toString(nums));
            }
            // ищем число которое можно увеличить
            int i = count - 1;
            for (; i > 0 && nums[i] == max; i--) {
                nums[i] = 0;//  все числа до этого числа 0
            }
            // увеличиваем
            nums[i]++;
        }
        return result;
    }

    static private boolean checkIncrease(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i + 1] <= nums[i]) return false;
        }
        return true;
    }
//----------------------------------Способ 2 быстрее------------------------------------------------------//

    static List<String> generateUnique1(int count, int max) {
        List<String> result = new ArrayList<>();
        if (count <= 0 || count > max + 1) return result;
        int[] nums = new int[count];
        while (nums[0] <= max) {
            if (madeIncrease(nums, max)) {
                result.add(Arrays.toString(nums));
            }
            // ищем число которое можно увеличить
            int i = count - 1;
            for (; i > 0 && nums[i] == max; i--) {
                nums[i] = 0;//  все числа до этого числа 0
            }
            // увеличиваем
            nums[i]++;
        }
        return result;
    }

    static private boolean madeIncrease(int[] nums, int max) {
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i + 1] <= nums[i]) {
                if (nums[i] < max) {
                    nums[i + 1] = nums[i] + 1;
                } else {
                    nums[i + 1] = max;// сокращает количетво false
                    return false;
                }
            }
        }
        return true;
    }

    //----------------------------------------Способ 3 оптимальный--------------------------------
    static List<String> generateUnique2(int count, int max) {
        if (count <= 0 || count > max + 1) return List.of();
        List<String> result = new ArrayList<>();
        int[] nums = new int[count];
        int i = 0;
        while (nums[0] <= maxValue(count, max, 0)) {
            makeIncreaseFromPosition(nums, count, i);
            result.add(Arrays.toString(nums));
            // ищем число которое можно увеличить
            i = count - 1;
            while (i > 0 && nums[i] == maxValue(count, max, i)) {
                i--;
            }
            // увеличиваем
            nums[i]++;
        }
        return result;
    }

    static private int maxValue(int count, int maxNumber, int position) {

        return maxNumber - (count - 1 - position);
    }

    static private void makeIncreaseFromPosition(int[] nums, int count, int position) {
        for (int j = position + 1; j < count; j++) {
            nums[j] = nums[j - 1] + 1;
        }
    }
}

package org.example;

public class RainWater {
    static void main() {
        System.out.println(getWater(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));//6
        System.out.println(getWater(new int[]{4, 2, 0, 3, 2, 5}));//9
    }

    private static int getWater(int[] height) {
            if (height == null || height.length == 0) {
                return 0;
            }

            int left = 0;
            int right = height.length - 1;
            int leftMax = 0;
            int rightMax = 0;
            int water = 0;

            while (left < right) {
                if (height[left] < height[right]) {
                    if (height[left] >= leftMax) {
                        leftMax = height[left];
                    } else {
                        water += leftMax - height[left];
                    }
                    left++;
                } else {
                    if (height[right] >= rightMax) {
                        rightMax = height[right];
                    } else {
                        water += rightMax - height[right];
                    }
                    right--;
                }
            }

            return water;
    }
}

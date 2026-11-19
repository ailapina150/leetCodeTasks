package org.example;


//Дан целочисленный массив height длины n. На плоскости проведено n вертикальных линий,
//где концы i-й линии находятся в точках (i, 0) и (i, height[i]).
//Необходимо найти две линии, которые вместе с осью x образуют резервуар, вмещающий наибольший объем воды.
//Верните максимальный объем воды, который может вместить такой резервуар.
public class Water {
    static void main() {
        System.out.println(maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));//49
        System.out.println(maxArea(new int[]{1, 1}));//1
    }

    private static int maxArea(int[] num) {
        int max = 0;
        for (int i = 0; i < num.length; i++) {
            for (int j = num.length - 1; j > i; j--) {
                int water = getArea(num, i, j);
                if (water > max) {
                    max = water;
                }
            }
        }
        return max;
    }

    private static int getArea(int[] num, int i, int j) {
        return (j - i) * Math.min(num[i], num[j]);
    }
}

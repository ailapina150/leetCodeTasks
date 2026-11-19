package org.example;

public class MaxProfit {
    static void main() {
        System.out.println(maxProfit1(new int[]{7,1,5,3,6,4}));//5
        System.out.println(maxProfit1(new int[]{7,6,4,3,1}));//0
    }

    public static int maxProfit(int[] num) {
        int max = 0;
        for (int i = 0; i < num.length; i++) {
            for (int j = num.length - 1; j > i; j--) {
                int profit = num[j]-num[i];
                if (profit > max) {
                    max = profit;
                }
            }
        }
        return max;
    }

    public static int maxProfit1(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;              // лучшая цена покупки
            } else if (price - minPrice > maxProfit) {
                maxProfit = price - minPrice;  // лучшая сделка
            }
        }
        return maxProfit;
    }
}

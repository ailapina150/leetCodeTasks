package org.example

fun main() {
    println(maxProfit(intArrayOf(7, 1, 5, 3, 6, 4))) //5
    println(MaxProfit.maxProfit(intArrayOf(7, 6, 4, 3, 1))) //0
}

fun maxProfit(nums: IntArray): Int {
    var maxprofit = 0
    var minPrise = nums[0]
    for (i in nums) {
        if (i < minPrise) {
            minPrise = i
        } else if( i-minPrise > maxprofit) {
            maxprofit = i - minPrise;
        }
    }
    return maxprofit
}

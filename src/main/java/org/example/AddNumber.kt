package org.example

import kotlin.math.pow

fun main() {
    addNumbers(intArrayOf(2, 4, 3), intArrayOf(5, 6, 4)).forEach { print("$it ") } //"[708]"
    println()
    addNumbers1(intArrayOf(2, 4, 3), intArrayOf(5, 6, 4)).forEach { print("$it ") } //"[708]"
    println()
    addNumbers(intArrayOf(0), intArrayOf(0)).forEach { print("$it ") } //"[0]"
    println()
    addNumbers(intArrayOf(9, 9, 9, 9, 9, 9, 9), intArrayOf(9, 9, 9, 9)).forEach { print("$it ") } //"[8,9,9,9,0,0,0,1]"
    println()
    addNumbers1(intArrayOf(9, 9, 9, 9, 9, 9, 9), intArrayOf(9, 9, 9, 9)).forEach { print("$it ") } //"[8,9,9,9,0,0,0,1]"
    println()
}

fun addNumbers(num1: IntArray, num2: IntArray): IntArray {
    val sum = arrayToNums(num1) + arrayToNums(num2)
    return numToArray(sum)
}

fun arrayToNums(num: IntArray): Int {
    var result = 0
    for (i in num.indices) {
        result += num[i] * 10.0.pow(i.toDouble()).toInt()
    }
    return result
}

fun numToArray(num: Int): IntArray {
    val result = mutableListOf<Int>();
    var remander = num;
    while (remander > 0) {
        result.add((remander % 10));
        remander /= 10;
    }
    return result.toIntArray();
}

fun addNumbers1(num1: IntArray, num2: IntArray): IntArray {
    val result = mutableListOf<Int>();
    var extra = 0;
    for (i in 0 until maxOf(num1.size, num2.size)) {
        val first = if (i < num1.size) num1[num1.size - i - 1] else 0
        val second = if (i < num2.size) num2[num2.size - i - 1] else 0
        var num = first + second + extra
        if (num > 9) {
            num %= 10
            extra = 1
        } else {
            extra = 0
        }
        result.add(num)
    }
    if (extra != 0) {
        result.add(extra)
    }
    return result.toIntArray();
}
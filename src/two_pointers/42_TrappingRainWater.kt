package two_pointers

/**
 * Given n non-negative integers representing an elevation map where the width of each bar is 1,
 * compute how much water it can trap after raining.
 *
 * Input: height = `[0,1,0,2,1,0,1,3,2,1,2,1]`
 * Output: 6
 */

fun main() {
    println(trapOptimal(intArrayOf(0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1)))
}

/**
 * Time complexity: O(n^2)
 * Space complexity: O(1)
 */
fun trapBruteForce(height: IntArray): Int {
    val n = height.size
    var totalWater = 0

    for (i in 0 until n) {
        var maxLeft = 0
        var maxRight = 0

        for (j in 0..i) {
            maxLeft = maxOf(maxLeft, height[j])
        }

        for (j in i until n) {
            maxRight = maxOf(maxRight, height[j])
        }

        totalWater += minOf(maxLeft, maxRight) - height[i]
    }

    return totalWater
}

/**
 * We can optimize the brute-force solution by precomputing the maximum heights on both sides.
 *
 * Create two arrays:
 * - `leftMax[i]`: Maximum height from index 0 to i.
 * - `rightMax[i]`: Maximum height from index i to n-1.
 *
 * Time complexity: O(n)
 * Space complexity: O(n)
 */
fun trapDp(height: IntArray): Int {
    val n = height.size
    val leftMax = IntArray(n)
    val rightMax = IntArray(n)

    leftMax[0] = height[0]
    for (i in 1 until n) {
        leftMax[i] = maxOf(leftMax[i - 1], height[i])
    }

    rightMax[n - 1] = height[n - 1]
    for (i in n - 2 downTo 0) {
        rightMax[i] = maxOf(rightMax[i + 1], height[i])
    }
    var totalWater = 0
    for (i in 0 until n) {
        totalWater += minOf(leftMax[i], rightMax[i]) - height[i]
    }
    return totalWater
}

/**
 * Core intuition
 *
 * For every index i, the amount of water it can hold depends on two things:
 * 1. The tallest bar to its left.
 * 2. The tallest bar to its right.
 *
 * The water level is limited by the shorter of these two boundaries.
 *
 * Time complexity: O(n)
 * Space complexity: O(1)
 */
fun trapOptimal(height: IntArray): Int {
    var start = 0
    var end = height.lastIndex
    var maxStart = height[0]
    var maxEnd = height[height.lastIndex]
    var total = 0

    while (start < end) {
        if (height[start] <= height[end]) {
            start++
            maxStart = maxOf(height[start], maxStart)
            total += maxStart - height[start]
        } else {
            end--
            maxEnd = maxOf(height[end], maxEnd)
            total += maxEnd - height[end]
        }
    }
    return total
}

package dp_or_memoization

// https://www.geeksforgeeks.org/dsa/count-ways-reach-nth-stair/
/**
 * You are climbing a staircase. It takes n steps to reach the top.
 * Each time you can either climb 1 or 2 steps. In how many distinct ways can you climb to the top?
 */
fun main() {
    println(climbStairsDpSpaceOptimized(7))
}

// https://www.geeksforgeeks.org/dsa/count-ways-reach-nth-stair/
/**
 * In this approach, we observe that to reach the nth stair, one can come either from the (n−1)th or (n−2)th stair.
 *
 * Time complexity: O(2^n)
 * Space complexity: O(n)
 */
fun climbStairsRec(n: Int): Int {
    if (n == 0 || n == 1) {
        return 1
    }
    return climbStairsRec(n - 1) + climbStairsRec(n - 2)
}

/**
 * In this approach, we notice that the same subproblems are being solved multiple times.
 * For example, countWays(n) calls countWays(n-1) and countWays(n-2),
 * and countWays(n-1) again calls countWays(n-2) and countWays(n-3)
 *
 * Time complexity: O(n)
 * Space complexity: O(n)
 */
fun climbStairsMemoization(n: Int): Int {
    val dp = IntArray(n + 1) { -1 }

    fun climbStairsRec(n: Int): Int {
        if (n == 0 || n == 1) return 1
        if (dp[n] != -1) return dp[n]
        return climbStairsRec(n - 1) + climbStairsRec(n - 2)
    }
    return climbStairsRec(n)
}

/**
 * In this approach, we are iteratively calculating the answers from the ground up,
 * beginning with the smallest subproblems - the first two stairs. Using these base values,
 * we then find the answers for subsequent stairs one by one.
 *
 * Time complexity: O(n)
 * Space complexity: O(n)
 */
fun climbStairsDp(n: Int): Int {
    val numSteps = IntArray(n + 1) { 1 }
    for (i in 2..n) {
        numSteps[i] = numSteps[i - 1] + numSteps[i - 2]
    }
    return numSteps[n]
}

/**
 * In this approach, we observe that in order to calculate value for a particular state,
 * we only need answers for previous two states. Hence, we store the results of the previous two states,
 * and as we move forward, we update them to compute the next values.
 *
 * Time complexity: O(n)
 * Space complexity: O(1)
 */
fun climbStairsDpSpaceOptimized(n: Int): Int {
    var n0 = 1 // 0
    var n1 = 1 // 1
    for (i in 2..n) {
        val next = n0 + n1
        n0 = n1
        n1 = next
    }
    return n1
}
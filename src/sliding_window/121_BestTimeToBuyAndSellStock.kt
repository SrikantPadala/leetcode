package sliding_window

/**
 * You are given an array `prices` where `prices[i]` is the price of a given stock on the `ith` day.
 * You want to maximize your profit by choosing a single day to buy one stock and choosing a different
 * day in the future to sell that stock.
 *
 * Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.
 *
 * Example 1:
 *
 * Input: `prices = [7,1,5,3,6,4]`
 * Output: `5`
 * Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
 * Note that buying on day 2 and selling on day 1 is not allowed because you must buy before you sell.
 */
fun main() {
    println(maxProfitBruteForce(intArrayOf(7, 1, 5, 3, 6, 4)))
    println(maxProfit(intArrayOf(7, 1, 5, 3, 6, 4)))
    println(maxProfit(intArrayOf(7, 6, 4, 3, 1)))
}

/**
 * Time complexity: O(n^2)
 * Space complexity: O(1)
 */
fun maxProfitBruteForce(prices: IntArray): Int {
    var maxProfit = 0
    for (i in 0 until prices.lastIndex) {
        for (j in i + 1 .. prices.lastIndex) {
            val profit = prices[j] - prices[i]
            if (profit > 0 && maxProfit < profit) {
                maxProfit = profit
            }
        }
    }
    return maxProfit
}

/**
 * To maximize profit on a particular selling day, we should have bought at the lowest price seen before that day.
 *
 * Time complexity: O(n)
 * Space complexity: O(1)
 */
fun maxProfit(prices: IntArray): Int {
    var minPrice = prices[0]
    var maxProfit = 0
    for (index in 1 until prices.size) {
        if (prices[index] < minPrice) {
            minPrice = prices[index]
        } else {
            val profit = prices[index] - minPrice
            if (profit > maxProfit) {
                maxProfit = profit
            }
        }
    }

    return maxProfit
}
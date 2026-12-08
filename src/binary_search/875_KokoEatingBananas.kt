package binary_search

import kotlin.math.ceil

/**
 * Koko loves to eat bananas. There are `n` piles of bananas, the `ith` pile has `piles[i]` bananas.
 * The guards have gone and will come back in h hours.
 *
 * Koko can decide her bananas-per-hour eating speed of k.
 * Each hour, she chooses some pile of bananas and eats k bananas from that pile.
 * If the pile has less than k bananas, she eats all of them instead and will not eat any more bananas during this hour.
 * `
 * Koko likes to eat slowly but still wants to finish eating all the bananas before the guards return.
 * Return the minimum integer k such that she can eat all the bananas within h hours.
 *
 * Input: piles = [3,6,7,11], h = 8
 *
 * Output: 4
 *
 * Explanation:
 * At a speed of 4 bananas per hour, Koko takes 1, 2, 2, and 3 hours to finish the respective piles, totaling 8 hours.
 *
 *
 */
fun main() {
    println(minEatingSpeedBruteForce(intArrayOf(30, 11, 23, 4, 20), 5))
    println(minEatingSpeedOptimal(intArrayOf(30, 11, 23, 4, 20), 5))
    println(minEatingSpeed(intArrayOf(805306368,805306368,805306368), 1000000000))
}

/**
 * Time complexity: O(n * (max value in piles)
 * Space complexity: O(1)
 */
fun minEatingSpeedBruteForce(piles: IntArray, h: Int): Int {
    fun canFinish(k: Int): Boolean {
        var time = 0L
        for (pile in piles) {
            time += ceil(pile.toDouble() / k).toInt() // (pile + k - 1) / k
        }
        return time <= h
    }

    for (k in 1..piles.max()) {
        if (canFinish(k)) return k
    }
    return 1
}

/**
 * Time complexity: O(n * log (max value in piles)
 * Space complexity: O(1)
 */
fun minEatingSpeed(piles: IntArray, h: Int): Int {
    fun canFinish(k: Int): Boolean {
        var time = 0L // total can be greater than Int.MAX_VALUE
        for (pile in piles) {
            time += (pile + k - 1) / k
        }
        return time <= h
    }

    var i = 1
    var j = piles.max()
    var k: Int
    var res = j
    while (i <= j) {
        k = (i + j) / 2
        if (canFinish(k)) {
            res = k
            j = k - 1
        } else {
            i = k + 1
        }
    }
    return res
}

fun minEatingSpeedOptimal(piles: IntArray, h: Int): Int {
    fun canFinish(k: Int): Boolean {
        var time = 0
        for (pile in piles) {
            time += (pile + k - 1) / k
            if (time > h) return false
        }
        return true
    }

    var i = 1; var j = piles.max(); var res = j
    while (i <= j) {
        val k = (i + j) / 2
        if (canFinish(k)) {
            res = k
            j = k - 1
        } else {
            i = k + 1
        }
    }
    return res
}
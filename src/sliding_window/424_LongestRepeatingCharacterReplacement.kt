package sliding_window

/**
 * You are given a string `s` and an integer `k`. You can choose any character of the string and change it to
 * any other uppercase English character. You can perform this operation at most `k` times.
 *
 * Return the length of the longest substring containing the same letter you can get after performing the above operations.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 100,000
 * - 0 <= k <= s.length
 * - s consists of only uppercase english characters.
 *
 * Example 2:
 *
 * Input: s = "AABABBA", k = 1
 * Output: 4
 * Explanation: Replace the one 'A' in the middle with 'B' and form "AABBBBA".
 * The substring "BBBB" has the longest repeating letters, which is 4.
 * There may exist other ways to achieve this answer too.
 */
fun main() {
    println(characterReplacementOptimal("AAABBC", 1))
    println(characterReplacementOptimal("AAABBBBBCBBB", 1))
}

// https://www.youtube.com/watch?v=gqXU1UyA8pk
/**
 * Inside any window `[l..r]`, suppose:
 * - We know `maxFreq` = count of the most frequent character in that window.
 * - Window length = `r - l + 1`
 *
 * To make the whole window a single repeating character, we need:
 * (replacements needed) = window size - maxFreq
 *
 * The window is valid if: `window size - maxFreq ≤ k`
 *
 * Time complexity: O(26*n)
 * Space complexity: O(26) -> O(1)
 */
fun characterReplacement(s: String, k: Int): Int {
    val count = IntArray(26)
    var left = 0
    var result = 0

    for (right in s.indices) {
        count[s[right] - 'A']++
        while ((right - left + 1) - count.max() > k) {
            count[s[left] - 'A']--
            left++
        }
        result = maxOf(result, right - left + 1)
    }

    return result
}

// https://chatgpt.com/c/6b2c03ce-8308-83e8-83f5-daf7e2c29faf
/**
 * The stale maxFrequency allows the algorithm to retain a window of length 4,
 * but that length was already achievable by a genuinely valid window earlier.
 * The stale maximum helps avoid unnecessary shrinking, but doesn't change the final answer.
 *
 * Time complexity: O(n)
 * Space complexity: O(26) -> O(1)
 */
fun characterReplacementOptimal(s: String, k: Int): Int {
    val count = IntArray(26)
    var maxFreq = 0
    var left = 0
    var result = 0

    for (right in s.indices) {
        val idx = s[right] - 'A'
        count[idx]++
        maxFreq = maxOf(maxFreq, count[idx])
        while ((right - left + 1) - maxFreq > k) {
            count[s[left] - 'A']--
            left++
        }
        result = maxOf(result, right - left + 1)
    }

    return result
}

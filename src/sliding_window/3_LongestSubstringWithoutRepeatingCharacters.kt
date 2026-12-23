package sliding_window

/**
 * Given a string s, find the length of the longest substring without duplicate characters.
 *
 * Constraints:
 *
 * 0 <= s.length <= 10^5
 *
 * s consists of English letters, digits, symbols and spaces.
 *
 * Example:
 *
 * Input: s = "pwwkew"
 * Output: 3
 * Explanation: The answer is "wke", with the length of 3.
 * Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.
 */
fun main() {
    println(lengthOfLongestSubstring("pwwkew"))
    println(lengthOfLongestSubstringOptimal("pwwkew"))
}

/**
 * The key idea is to maintain a sliding window containing only unique characters.
 *
 * We use:
 * - left: Starting index of the current window.
 * - right: Ending index of the current window.
 * - lastSeen: HashMap storing the most recent index of each character.
 * - maxLength: Maximum length found so far.
 *
 * When we encounter a repeating character, we don't need to move `left` one position at a time.
 * Instead, we can directly jump `left` to the position immediately after the previous occurrence.
 *
 * Time complexity: O(n)
 * Space complexity: O(min(n, size of character set))
 */
fun lengthOfLongestSubstring(s: String): Int {
    val lastSeen = HashMap<Char, Int>()
    var left = 0
    var maxLength = 0

    for (right in s.indices) {
        val ch = s[right]
        val previousIndex = lastSeen[ch]
        if (previousIndex != null && previousIndex >= left) {
            left = previousIndex + 1
        }
        lastSeen[ch] = right
        maxLength = maxOf(maxLength, right - left + 1)
    }

    return maxLength
}

fun lengthOfLongestSubstringOptimal(s: String): Int {
    val lastSeen = IntArray(256) { -1 }
    var left = 0
    var maxLength = 0

    for (right in s.indices) {
        val ch = s[right]
        val previousIndex = lastSeen[ch.code]
        if (previousIndex != -1 && previousIndex >= left) {
            left = previousIndex + 1
        }
        lastSeen[ch.code] = right
        maxLength = maxOf(maxLength, right - left + 1)
    }

    return maxLength
}
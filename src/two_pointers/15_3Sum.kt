package two_pointers

/**
 * Given an integer array nums, return all the triplets `[nums[i], nums[j], nums[k]]`
 * such that `i != j`, `i != k`, and `j != k`, and `nums[i] + nums[j] + nums[k] == 0`.
 *
 * Notice that the solution set must not contain duplicate triplets.
 */
fun main() {
    println(threeSum(intArrayOf(2, -3, 0, -2, -5, -5, -4, 1, 2, -2, 2, 0, 2, -4, 5, 5, -10)).toString())
    println(threeSum(intArrayOf(-1, 0, 1, 2, -1, -4, -2, -3, 3, 0, 4)).toString())
}

/**
 * Time complexity: O(n^2)
 * Space complexity: O(1) excluding result
 */
fun threeSum(nums: IntArray): List<List<Int>> {
    nums.sort()
    val result = mutableListOf<List<Int>>()
    val n = nums.size
    var i = 0

    while (i < n - 2) {
        var j = i + 1
        var k = n - 1
        while (j < k) {
            val sum = nums[i] + nums[j] + nums[k]
            if (sum == 0) {
                result.add(listOf(nums[i], nums[j], nums[k]))
                do j++
                while (j < k && nums[j] == nums[j - 1])
                do k--
                while (j < k && nums[k] == nums[k + 1])
            } else if (sum < 0) {
                j++
            } else {
                k--
            }
        }
        do i++
        while (i < n - 2 && nums[i] == nums[i - 1])
    }
    return result
}
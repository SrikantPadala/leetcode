package binary_search

/**
 * Given an array of integers `nums` which is sorted in ascending order, and an integer target,
 * write a function to search `target` in `nums`. If `target` exists, then return its `index`. Otherwise, return `-1`.
 */
fun main() {
    val nums = intArrayOf(-1,0,3,5,9,12)
    println(searchRecursive(nums, 10))
    println(searchIterative(nums, 10))
    println(nums.binarySearch(10)) // returns inverted insertion point
}

/**
 * Time complexity: O(log n)
 * Space complexity: O(log n)
 */
fun searchRecursive(nums: IntArray, target: Int): Int {
    fun search(start: Int, end: Int): Int {
        if (start > end) return -1 // return -start-1 for inverted insertion point
        val mid = start + (end - start) / 2
        return when {
            target == nums[mid] -> mid
            target < nums[mid] -> search(start, mid - 1)
            else -> search(mid + 1, end)
        }
    }

    return search(0, nums.lastIndex)
}

/**
 * Time complexity: O(log n)
 * Space complexity: O(1)
 */
fun searchIterative(nums: IntArray, target: Int): Int {
    var start = 0
    var end = nums.lastIndex
    while (start <= end) {
        val mid = start + (end - start) / 2
        when {
            nums[mid] == target -> return mid
            target < nums[mid] -> end = mid - 1
            else -> start = mid + 1
        }
    }
    return -1 // // return -start-1 for inverted insertion point
}
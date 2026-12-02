package binary_search

/**
 * You are given an `m x n` integer matrix `matrix` with the following two properties:
 *
 * - Each row is sorted in non-decreasing order.
 * - The first integer of each row is greater than the last integer of the previous row.
 *
 * Given an integer target, return true if target is in matrix or false otherwise.
 *
 * You must write a solution in O(log(m * n)) time complexity.
 */
fun main() {
    println(
        searchMatrixOptimal(
            matrix = arrayOf(intArrayOf(1, 3, 5, 7), intArrayOf(10, 11, 16, 20), intArrayOf(23, 30, 34, 60)),
            target = 3
        )
    )
}

/**
 * Time complexity: O(m*n)
 * Space complexity: O(1)
 */
fun searchMatrixBruteForce(matrix: Array<IntArray>, target: Int): Boolean {
    for (row in matrix) {
        for (num in row) {
            if (num == target) return true
        }
    }
    return false
}

/**
 * Binary search each row
 *
 * Time complexity: O(m* log n)
 * Space complexity: O(1)
 */
fun searchMatrixBSRow(matrix: Array<IntArray>, target: Int): Boolean {
    fun binarySearch(nums: IntArray, target: Int): Boolean {
        var left = 0
        var right = nums.lastIndex
        while (left <= right) {
            val mid = left + (right - left) / 2
            when {
                nums[mid] == target -> return true
                nums[mid] < target -> left = mid + 1
                else -> right = mid - 1
            }
        }
        return false
    }

    for (row in matrix) {
        if (binarySearch(row, target)) {
            return true
        }
    }
    return false
}

/**
 * Time complexity: O(m+n)
 * Space complexity: O(1)
 */
fun searchMatrixTwoPointer(matrix: Array<IntArray>, target: Int): Boolean {
    val m = matrix.size - 1
    val n = matrix[0].size - 1

    var i = 0
    var j = n

    while (i <= m && j >= 0) {
        if (matrix[i][j] == target) return true
        else if (target > matrix[i][j]) i++
        else j--
    }
    return false
}

/**
 * Treat the Matrix as a 1D Sorted Array
 *
 * Time complexity: O(log(m*n))
 * Space complexity: O(1)
 */
fun searchMatrixOptimal(matrix: Array<IntArray>, target: Int): Boolean {
    val m = matrix.size
    val n = matrix[0].size
    var left = 0
    var right = m * n - 1

    while (left <= right) {
        val mid = left + (right - left) / 2
        val row = mid / n // Integer division tells us which row contains the element.
        val col = mid % n // Modulo tells us the column position within that row.
        val value = matrix[row][col]
        when {
            value == target -> return true
            value < target -> left = mid + 1
            else -> right = mid - 1
        }
    }

    return false
}

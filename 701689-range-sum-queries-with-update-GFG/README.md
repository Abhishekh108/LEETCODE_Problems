# [Range Sum Queries with Update](https://www.geeksforgeeks.org/problems/range-sum-queries2353/1)
## Medium
Given an integer array arr[] and a 2D array queries[][], where each query is one of the following two types:Type 1: [1, l, r] -&gt;&nbsp; Return the sum of all elements in the range [l, r] (both inclusive).Type 2: [2, index, value] -&gt; Update arr[index] to value.Return an array containing the answers to all Type 1 queries in the order they appear in queries[][].Note: Use 0-based indexing.Examples:Input: arr[] = [1, 3, 5, 7, 9, 11], queries = [[1, 0, 2], [2, 3, 17], [1, 0, 5]]
Output: [9, 46]
Explanation: Query [1, 0, 2]: The sum of elements from index 0 to 2 is 1 + 3 + 5 = 9.
Query [2, 3, 17]: Update the value at index 3 from 7 to 17.
Query [1, 0, 5]: The sum of elements from index 0 to 5 is 1 + 3 + 5 + 17 + 9 + 11 = 46.
Input: arr[] = [2, 4, 6, 8], queries[][] = [[1, 1, 3], [2, 2, 10], [1, 0, 2], [2, 0, 5], [1, 0, 3]]
Output: [18, 16, 27]
Explanation: Query [1, 1, 3]: The sum of elements from index 1 to 3 is 4 + 6 + 8 = 18.
Query [2, 2, 10]: Update the value at index 2 from 6 to 10.
Query [1, 0, 2]: The sum of elements from index 0 to 2 is 2 + 4 + 10 = 16.
Query [2, 0, 5]: Update the value at index 0 from 2 to 5.
Query [1, 0, 3]: The sum of elements from index 0 to 3 is 5 + 4 + 10 + 8 = 27.
# [Range Sum Query](https://www.geeksforgeeks.org/problems/sum-of-query-ii5310/1)
## Medium
Given an array arr[] of integers and a 2D array queries[][], where each query is of the form [l, r], find the sum of all elements from index l to r for each query.Note: Array is 1-Indexed.Examples :Input: arr[] = [1, 2, 3, 4], queries[][] = [[1, 4], [2, 3]]
Output: [10, 5]
Explanation: In the first query we need sum from 1 to 4 which is 1+2+3+4 = 10. In the second query we need sum from 2 to 3 which is 2 + 3 = 5.Input: arr[] = [26, 30, 48, 29, 8], queries[][] = [[4, 4], [2, 3]]
Output: [29, 78]
Explanation: In the first query we need sum from 4 to 4 which is 29. In the second query we need sum from 2 to 3 which is 30 + 48 = 78.
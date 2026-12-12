# [Max Distance Between Two in Array](https://www.geeksforgeeks.org/problems/count-number-of-elements-between-two-given-elements-in-array4044/1?source=explore)
## Easy
Given an unsorted array arr[] and two integers x and y, find the number of elements between the first occurrence of x and the last occurrence of y, excluding x and y themselves.If either x or y is not present in the array, return -1.If either x or y appears multiple times, consider the occurrences that are farthest apart.If x and y are equal, consider their first and last occurrences. If both refer to the same index, return -1.Examples:Input: arr[] = [4, 2, 1, 10, 6], x = 4, y = 6
Output: 3
Explanation: We have an array [4, 2, 1, 10, 6] and x = 4 and y = 6. Elements between them are [2, 1, 10] Input: arr[] = [3, 2, 7, 2, 6, 1, 4], x = 2, y = 4
Output: 4Explanation: The farthest 2 and 4 have four elements between them.Input: arr[] = [2, 5, 7], x = 2, y = 2
Output: -1
Explanation: The element 2 occurs only once, so both x and y refer to the same index. Hence, return -1.Input: arr[] = [2, 5, 7, 2], x = 2, y = 2
Output: 2
Explanation: The first and last occurrences of 2 are at indices 0 and 3. The elements between them are [5, 7]. Hence, the count is 2.
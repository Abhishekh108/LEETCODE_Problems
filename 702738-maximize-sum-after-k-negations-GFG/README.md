# [Maximize Sum After k Negations](https://www.geeksforgeeks.org/problems/maximize-sum-after-k-negations1149/1?source=explore)
## Easy
Given an integer array arr[] and an integer k, perform exactly k operations on the array. In one operation, you can select any element and change its sign: Replace arr[i] with -arr[i]. The same element can be selected multiple times. Return the maximum possible sum of the array after exactly k operations.Examples:Input: arr[] = [1, 2, -3, 4, 5], k = 1
Output: 15
Explanation: Change -3 to 3. The resulting array is [1, 2, 3, 4, 5], whose sum is 15.Input: arr[] = [5, -2, 5, -4, 5, -12, 5, 5, 5, 20], k = 5
Output: 68
Explanation: Change -12, -4, and -2 to positive values using three operations. The remaining two operations can be performed on the same element, changing its sign twice. Therefore, the maximum sum remains 68.
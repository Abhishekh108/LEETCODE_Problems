# [Kth in Two Arrays Sums](https://www.geeksforgeeks.org/problems/nth-item-through-sum3544/1?source=explore)
## Easy
Given two integer arrays a[] and b[], create a set containing all possible sums formed by adding one element from a and one element from b.Each sum is of the form a[i] + b[j], where 0 ≤ i &lt; a.size() and 0 ≤ j &lt; b.size()Since it is a set, only distinct sums are considered. Return the k-th smallest in the sorted order of these unique sums.If the number of unique sums is less than k, return -1.Examples:Input: a = [1, 2], b = [3, 4], k = 3
Output: 6
Explaination: The set of sums are in the order 4, 5, 6.Input: a = [1, 3, 4, 8, 10], b = [20, 22, 30, 40], k = 4
Output: 25
Explaination: The numbers before it are 21, 23 and 24.
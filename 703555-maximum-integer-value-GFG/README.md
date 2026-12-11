# [Maximum Integer Value](https://www.geeksforgeeks.org/problems/maximum-integer-value1434/1?source=explore)
## Easy
Given a string s consisting of digits (0–9), insert either the '+' or '*' operator between every pair of adjacent digits. The expression is evaluated strictly from left to right, and each digit must be used exactly once in the given order.Determine the maximum possible value that can be obtained by choosing the operators optimally.Examples :Input: s = "01230"
Output: 9
Explanation: 
One optimal expression is: 0 + 1 + 2 * 3 + 0
Since the expression is evaluated strictly from left to right:
0 + 1 = 1
1 + 2 = 3
3 * 3 = 9
9 + 0 = 9
Hence, the maximum possible value is 9.Input: s = "891"
Output: 73
Explanation:
One optimal expression is: 8 * 9 + 1
Evaluating from left to right:
8 * 9 = 72
72 + 1 = 73
Thus, the maximum possible value is 73.

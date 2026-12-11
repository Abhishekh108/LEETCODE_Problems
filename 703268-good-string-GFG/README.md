# [Good String](https://www.geeksforgeeks.org/problems/good-string5712/1?source=explore)
## Easy
Given a string s, find if it is good. A string is considered good if the cyclic distance between every pair of adjacent characters is exactly 1.&nbsp;

&nbsp;The cyclic distance between two characters is the minimum distance in a circular arrangement of characters from 'a' to 'z'. &nbsp;For example, the distance between 'a' and 'c' is 2 and&nbsp;he distance between 'a' and 'y' is 2.&nbsp; 
A string of length 1 is always considered good.

Examples:
Input: s = "aaa"
Output: false
Explanation: distance between 'a' and 'a' is not 1.
Input: s = "cbc"
Output: true
Explanation: The distance between 'c' and 'b' is 1, and the distance between 'b' and 'c' is also 1.
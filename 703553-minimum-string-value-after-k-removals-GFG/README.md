# [Minimum String Value After K Removals](https://www.geeksforgeeks.org/problems/minimize-string-value1010/1?source=explore)
## Easy
Given a string of lowercase alphabets and a number k, the task is to find the&nbsp;minimum value of the string after removal of ‘k’ characters. The value&nbsp;of a string is defined as the sum of squares of the count of each distinct character.For example,&nbsp;consider the string “geeks”, here frequencies of characters are g -&gt; 1, e -&gt; 2, k -&gt; 1, s -&gt; 1 and value of the string is 12 + 22 + 12 + 12 = 7
Examples:
Input: s = "abccc", k = 1
Output: 6
Explanation: Remove one 'c', then frequencies become a -&gt; 1, b -&gt; 1, c -&gt; 2 and the value becomes 12 + 12 + 22 = 6

Input: s = "aaab", k = 2
Output: 2
Explanation: Remove 2 'a's, then frequencies become a -&gt; 1, b -&gt; 1 and value becomes 12 + 12 = 2
Constraints:1 ≤ k , |s| ≤ 104
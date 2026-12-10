# [Convert To Zig-Zag](https://www.geeksforgeeks.org/problems/convert-array-into-zig-zag-fashion1638/1)
## Easy
Given an array arr[] of distinct elements, rearrange the elements of the array in a zig-zag fashion so that the converted array is in the below form:arr[0] &lt; arr[1] &gt; arr[2] &lt; arr[3] &gt; arr[4] &lt; ...Note: Modify the given arr[] only. Multiple valid rearrangements may exist, so any one valid rearrangement is acceptable.ExamplesInput: arr[] = [4, 3, 7, 8, 6, 2, 1]
Output: [3, 7, 4, 8, 2, 6, 1]
Explanation:  After modification the array is 3 &lt; 7 &gt; 4 &lt; 8 &gt; 2 &lt; 6 &gt; 1.Input: arr[] = [4, 7, 8, 3, 2]
Output: [4, 8, 3, 7, 2]
Explanation: After modification the array will look like 4 &lt; 8 &gt; 3 &lt; 7 &gt; 2.Input: arr[] = [2, 8, 1, 7, 5, 9]
Output: [2, 8, 1, 7, 5, 9]Explanation: The array is already 2 &lt; 8 &gt; 1 &lt; 7 &gt; 5 &lt; 9, so it stays unchanged.
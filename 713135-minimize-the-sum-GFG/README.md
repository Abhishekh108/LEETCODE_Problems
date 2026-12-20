# [Minimize the sum](https://www.geeksforgeeks.org/problems/minimize-the-sum--170645/1?source=explore)
## Easy
Given an array arr[] of n integers, repeatedly perform the following operation until only one element remains in the array:Remove any two elements from the array.Compute their sum and add it to the answer.Insert the computed sum back into the array.Return the minimum possible value of the total sum obtained by performing the above operations.Examples:Input: arr[] = [1, 4, 7, 10]
Output: 39
Explanation: Choose 1 and 4, insert 5. Array becomes [5, 7, 10], total sum = 5.Choose 5 and 7, insert 12. Array becomes [12, 10], total sum = 17.Choose 12 and 10, insert 22. Array becomes [22], total sum = 39.Hence, the minimum total sum is 39.Input: arr[] = [1, 3, 7, 5, 6]
Output: 48
Explanation: Choose 1 and 3, insert 4. Array becomes [4, 7, 5, 6], total cost = 4.
Choose 4 and 5, insert 9. Array becomes [7, 6, 9], total cost = 13.
Choose 6 and 7, insert 13. Array becomes [9, 13], total cost = 26.
Choose 9 and 13, insert 22. Array becomes [22], total cost = 48.
Hence, the minimum total cost is 48.
# [Max Amount by Selling K Tickets](https://www.geeksforgeeks.org/problems/ticket-sellers3241/1?source=explore)
## Medium
Given an integer array arr[], where arr[i] denotes the number of tickets available with the i-th ticket seller.The price of each ticket is equal to the number of tickets remaining with that seller at the time of sale.A seller can sell at most one ticket at a time, and after each sale, the price of the next ticket from that seller decreases by 1.At most k tickets can be sold in total.Find the maximum amount that can be earned by selling at most k tickets. Return the answer modulo 10^9 + 7.Examples:Input: arr[] = [4, 3, 6, 2, 4], k = 3
Output: 15
Explanation: Sell two tickets from the seller with 6 tickets, priced at 6 and 5 respectively, and one ticket from a seller with 4 tickets, priced at 4. The maximum earning is 15.Input: arr[] = [5, 3, 5, 2, 4, 4], k = 2
Output: 10
Explanation: Sell one ticket from each of the two sellers with 5 tickets. Both tickets are priced at 5, giving a maximum earning of 10.
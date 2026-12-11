# [Time to Words](https://www.geeksforgeeks.org/problems/time-to-words3728/1)
## Easy
Given a time in hh:mm 12-hour format, convert it into words. The conversion follows standard time-telling rules:At the top of the hour (mm = 0), say the hour followed by o' clock.For minutes between 1 and 30, say the number of minutes past the current hour.For minutes between 31 and 59, say the number of minutes to the next hour.15 minutes is said as quarter, and 30 minutes is said as half, instead of spelling out the number.6:15 quarter past six
6:30 half past six
6:45 quarter to seven
6:47 thirteen minutes to sevenExamples:Input: h = 6, m = 0
Output: six o' clock
Explanation: 6H:0M is read as "six o' clock".Input: h = 6, m = 10
Output: ten minutes past six
Explanation: 6H:10M is read as "ten minutes past six".
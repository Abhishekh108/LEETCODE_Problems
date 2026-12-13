# [Winner in Pairwise Army Battles](https://www.geeksforgeeks.org/problems/countries-at-war2936/1?source=explore)
## Easy
Two armies, A and B, have the same number of soldiers. The power of their soldiers is given by arr1[] and arr2[], where the ith soldier of Army A fights only the ith soldier of Army B.If arr1[i] &gt; arr2[i], Army A wins the battle.If arr1[i] &lt; arr2[i], Army B wins the battle.If arr1[i] == arr2[i], both soldiers are eliminated.Return "A" if Army A wins more battles, "B" if Army B wins more battles, otherwise return "DRAW"Examples:Input: arr1[] = [2, 2], arr2[] = [5, 5]
Output: "B"
Explanation: Battle 1: 2 &lt; 5, so Army B wins.
Battle 2: 2 &lt; 5, so Army B wins.
Army B wins 2 battles, while Army A wins 0 battles. Therefore, the winner is "B".
Input: arr1[] = [9], arr2[] = [8]  
Output: "A"
Explanation: Battle 1: 9 &gt; 8, so Army A wins.
Army A wins 1 battle, while Army B wins 0 battles. Therefore, the winner is "A".
Constraints:1 ≤ arr1.size() ≤ 1060 ≤ arr1[i], arr2[i] ≤ 105
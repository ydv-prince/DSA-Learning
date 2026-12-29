# [Modified Game of Nim](https://www.geeksforgeeks.org/problems/variation-in-nim-game4317/1)
## Medium
Given an array arr[]. There are two players player1 and player2. A player can choose any of element from an array and remove it.
If the bitwise XOR of all remaining elements equals 0 after removal of the selected element, then that player loses.
Find the winner if player1 starts the game and both players play optimally.
Return 1 if player1 wins, else return 2.
Note: If the XOR of the array is initially 0, then player1 is considered as winner.
Examples:
Input: arr[] = [3, 3, 2]
Output: 2
Explanation: Optimal removal of values are 3, 2, 3 sequentially. Then the array is empty. So player2 wins.
Input: arr[] = [3, 3]
Output: 1
Explanation: Since the XOR of an array is already 0, player1 wins.

Constraints:1 ≤ arr.size() ≤ 10^5
0 ≤ arr[i] ≤ 10^9
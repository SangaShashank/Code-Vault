/*
Chess Tournament – Safe Queen Placement
Problem Statement:

A chess tournament organizer wants to arrange N queens on an N × N chessboard for a special puzzle challenge.

The queens must be positioned such that no two queens attack each other. 
A queen can attack another queen if both are in the same row, the same column, or the same diagonal.

The puzzle-solving system uses the backtracking technique. 
It places one queen in each row and checks whether the selected position is safe. 
If a position causes a conflict with an already placed queen, the system tries another column. 
If no valid position exists in the current row, it backtracks to the previous row and changes the earlier queen's position.

Given the board size N, write a program to determine the total number of distinct valid arrangements of 
N queens on an N × N chessboard using backtracking.

Input Format:

- The input contains a single integer N, representing the size of the chessboard.

Output Format:

Print the total number of distinct valid arrangements in the following format:

Number of solutions = <count>

Constraints:

- 1 ≤ N ≤ 10

Distinct arrangements are considered different if at least one queen occupies a different cell.

Sample Input 1:
4


Sample Output 1:
Number of solutions = 2


Sample Input 2:
5


Sample Output 2:
Number of solutions = 10
*/
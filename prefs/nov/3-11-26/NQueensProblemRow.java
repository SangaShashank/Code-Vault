/*/*
Akbar used to play chess with Birbal almost every evening.
Once Akbar has challanged Birbal to place the queens in each row of the board,
such that no queen should attack another queen on the board.

You are given an integer N, indicates the size of the board as N*N.
Your task is to help Birbal to find and win in this challange, 
if there is a solution, print the answer as shown in the samples
Otherwise, print "No Solution"

Input Format:
-------------
An integer N, size of the chess board.

Output Format:
--------------
Print any possible solution.


Sample Input-1:
---------------
4

Sample Output-1:
----------------
0010
1000
0001
0100

Sample Input-2:
---------------
3

Sample Output-2:
----------------
No Solution
*/
// ali bhai code kani manam kuda idhey nerchukunnam due to lab internal of daa 
import java.util.*;
public class NQueensProblemRow
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[][] board = new int[N][N];
        if (nqueens(board, 0))
        {
            for (int i = 0; i < N; i++)
            {
                for (int j = 0; j < N; j++)
                {
                    System.out.print(board[i][j]);
                }
                System.out.println("");
            }
        }
        else
        {
            System.out.println("No Solution");
        }
    }
    static boolean nqueens(int[][] board, int row)
    {
        if (row == board.length)          // all rows filled, so solution found
        {
            return true;
        }
        for (int col = board.length - 1; col >= 0; col--)   // CHANGED: right to left
        {
            if (isSafe(board, row, col))
            {
                board[row][col] = 1;      // place queen
                if (nqueens(board, row + 1))
                {
                    return true;          // stop at the first solution
                }
                board[row][col] = 0;      // backtrack
            }
        }
        return false;                     // no column works in this row
    }
    static boolean isSafe(int[][] board, int row, int col)
    {
        for (int i = 0; i < row; i++)                          // same column above
        {
            if (board[i][col] == 1) return false;
        }
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--)  // upper-left diagonal
        {
            if (board[i][j] == 1) return false;
        }
        for (int i = row, j = col; i >= 0 && j < board.length; i--, j++)  // upper-right diagonal
        {
            if (board[i][j] == 1) return false;
        }
        return true;
    }
}

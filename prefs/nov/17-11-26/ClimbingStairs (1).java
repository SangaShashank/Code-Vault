/*
Sharath is playing a game where there are N levels. Inorder to win the game he has to reach Nth level.

The rule book explains "In one step you can either cross one level or two levels".

Return the number of distinct possible ways to win the game.

Constraints:

    1 <= N <= 45

Input Format:
-------------
Line-1: An Integer N represents number of levels.
  
Output Format:
--------------
Print an integer.


Sample Input-1:
---------------
2
  
Sample Output-1:
----------------
2

Explanation:
------------
1. 1-level+ 1-level =2
2. 2 levels in one step.
   
Sample Input-2:
---------------
4
  
Sample Output-2:
----------------
5

Explanation:
------------
1. 1-level + 1-level + 1-level + 1-level = 4
2. 1-level + 1-level + 2-levels = 4
3. 1-level + 2-levels + 1-level = 4
4. 2-levels + 1-level + 1-level = 4
5. 2-levels + 2-levels  = 4


=== testcases ===
case =1
input =9
output =55
    
case =2
input =2
output =2
 
case =3
input =20
output =10946
 
case =4
input =25
output =121393
 
case =5
input =30
output =1346269
   
case =6
input =1
output =1
 
case =7
input =5
output =8
 
case =8
input =44
output =1134903170

*/
import java.util.*;

class ClimbingStairs 
{
	// Recursive implementation
	public int climbStairsRecur(int n) 
	{
		System.out.println("n " + n);
		if(n <= 2)
            return n;
        
        return climbStairsRecur(n-1) + climbStairsRecur(n-2);
    }

	// top down approach - Memoization
	public int climbStairsMem(int n) 
	{
        int[] memo=new int[n+1];
        
        if (n <= 2)
        {
            return n;
        } 
        else if (memo[n] != 0) 
        {
            // If we stored something in our cache reuse it and avoid recalculating everything
			return memo[n];
        } 
        else 
        {
			// store our calculation inside our cache so we don't have to recalculate it again for //memo[n]
            memo[n] = climbStairsMem(n-1) + climbStairsMem(n-2);
            return memo[n];
        }   
	}

	// bottom up approach - tabulation
	public int climbStairsTab(int n) 
	{
        if (n <= 2) {
            return n;
        }
        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[2] = 2;
        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
		System.out.println("Tabulation" + Arrays.toString(dp));
        return dp[n];
    }
   
    public static void main(String[] args)
    {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();     
		ClimbingStairs obj = new ClimbingStairs();

		System.out.println("Recursion: " + obj.climbStairsRecur(n));
		System.out.println("Memoization: " + obj.climbStairsMem(n));
		System.out.println("Tabulation: " + obj.climbStairsTab(n));
    }
}


/*
case=1
input=1
output=Recursion: 1
Memoization: 1
Tabulation: 1

case=2
input=2
output=Recursion: 2
Memoization: 2
Tabulation: 2

case=3
input=3
output=Recursion: 3
Memoization: 3
Tabulation: 3

case=4
input=4
output=Recursion: 5
Memoization: 5
Tabulation: 5

case=5
input=5
output=Recursion: 8
Memoization: 8
Tabulation: 8

case=6
input=6
output=Recursion: 13
Memoization: 13
Tabulation: 13

case=7
input=7
output=Recursion: 21
Memoization: 21
Tabulation: 21

case=8
input=8
output=Recursion: 34
Memoization: 34
Tabulation: 34

case=9
input=9
output=Recursion: 55
Memoization: 55
Tabulation: 55

case=10
input=10
output=Recursion: 89
Memoization: 89
Tabulation: 89
*/
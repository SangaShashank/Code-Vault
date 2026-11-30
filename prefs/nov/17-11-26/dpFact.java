import java.util.*;

class dpFact
{
	static HashMap<Integer, Integer> map = new HashMap<>();
	static int count;
	static int factorialRecur(int n)
	{
		count++;
		if (n == 0)
			return 1;
		return n * factorialRecur(n - 1);
	}

	// Start from the bottom and accumulating answers to the top
	static int factDPTabulation(int n)
	{
		int dp[] = new int[n + 1];

		// base case
		dp[0] = 1;
		for (int i = 1; i <= n; i++)
			dp[i] = dp[i-1] * i;

		return dp[n];
	}

	// If we need to find the value for some state say map(n), instead 
	// of starting from the base state that i.e map(0) we ask our answer 
	// from the states that can reach the destination state map(n) following 
	// the state transition relation, then it is the top-down fashion of DP. 

	static int factDPMemoized(int n)
	{
		count++;
		// To speed up we store the values of calculated states
		if(map.containsKey(n))
			return map.get(n);

		int factN = n * factDPMemoized(n - 1);
		map.put(n, factN);
		return factN;
	}

	// Memoized version to find factorial x
	static int factorial(int n)
	{
		// Memoized version to find factorial x.
		// To speed up we store the values of calculated states
		if(n < 3)
			return n;
		map.put(2, 2);
		return n * factDPMemoized(n - 1);
	}

	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n = sc.nextInt();
		System.out.println(dpFact.factorialRecur(n));
		System.out.println("count " + count);
		count = 0;
		System.out.println(dpFact.factorial(n));
		System.out.println("count " + count);
		count = 0;
		System.out.println(dpFact.factorial(n));
		System.out.println("count " + count);
		System.out.println(dpFact.factDPTabulation(n));
		System.out.println("count " + count);
	}
}


/*
case=1
input=0
output=1
count 1
0
count 0
0
count 0
1
count 0

case=2
input=1
output=1
count 2
1
count 0
1
count 0
1
count 0

case=3
input=2
output=22
count 3
2
count 0
2
count 0
2
count 0

case=4
input=3
output=6
count 4
6
count 1
6
count 1
6
count 1

case=5
input=4
output=24
count 5
24
count 2
24
count 1
24
count 1

case=6
input=5
output=120
count 6
120
count 3
120
count 1
120
count 1

case=7
input=6
output=720
count 7
720
count 4
720
count 1
720
count 1

case=8
input=7
output=5040
count 8
5040
count 5
5040
count 1
5040
count 1

case=9
input=8
output=40320
count 9
40320
count 6
40320
count 1
40320
count 1

case=10
input=9
output=362880
count 10
362880
count 7
362880
count 1
362880
count 1
*/
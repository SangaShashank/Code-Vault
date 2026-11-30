import java.util.*;

class dpFib
{
	static long count;
	static int fibR(int n)
	{
		count++;
		if(n <= 1)
			return n;
		return fibR(n - 1) + fibR(n - 2);
	}

	public static int fibMem(int n, Map<Integer,Integer> map)
	{
		count++;
		if(n <= 1)
			return n;

		if(map.containsKey(n))
			return map.get(n);

		int fibN = fibMem(n-1, map) + fibMem(n-2, map);
		map.put(n, fibN);

		return fibN; 
	}

	static int fibDP(int n)
	{
		count++;
		int dp[] = new int[n + 1];
		dp[0] = 0;
		dp[1] = 1;

		for (int i= 2; i <= n; i++)
			dp[i] = dp[i-1] + dp[i-2];

		System.out.println("fib DP: " + Arrays.toString(dp));

		return dp[n];
	}

	static int fib(int n)
	{
		// Memoized version to find fibonacci series
		// To speed up we store the values of calculated states
		HashMap<Integer, Integer> memoizedMap = new HashMap<>();

        memoizedMap.put(0, 0);
        memoizedMap.put(1, 1);

        return fibMem(n, memoizedMap);
	}

	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n = sc.nextInt();
		System.out.println("Recursion result: " + dpFib.fibR(n));
		System.out.println("fib Recur count: " + count);
		count = 0;
		System.out.println("Memoization result: " + dpFib.fib(n));
		System.out.println("fib Mem count: " + count);
		count = 0;
		System.out.println("Tabulation result: " + dpFib.fibDP(n));
		System.out.println("fib DP count: " + count);
	}
}

/*
case=1
input=1
output=Recursion result: 1
fib Recur count: 1
Memoization result: 1
fib Mem count: 1
fib DP: [0, 1]
Tabulation result: 1
fib DP count: 1

case=2
input=2
output=Recursion result: 1
fib Recur count: 3
Memoization result: 1
fib Mem count: 3
fib DP: [0, 1, 1]
Tabulation result: 1
fib DP count: 1

case=3
input=3
output=Recursion result: 2
fib Recur count: 5
Memoization result: 2
fib Mem count: 5
fib DP: [0, 1, 1, 2]
Tabulation result: 2
fib DP count: 1

case=4
input=4
output=Recursion result: 2
fib Recur count: 5
Memoization result: 2
fib Mem count: 5
fib DP: [0, 1, 1, 2]
Tabulation result: 2
fib DP count: 1

case=5
input=5
output=Recursion result: 5
fib Recur count: 15
Memoization result: 5
fib Mem count: 9
fib DP: [0, 1, 1, 2, 3, 5]
Tabulation result: 5
fib DP count: 1

case=6
input=6
output=Recursion result: 8
fib Recur count: 25
Memoization result: 8
fib Mem count: 11
fib DP: [0, 1, 1, 2, 3, 5, 8]
Tabulation result: 8
fib DP count: 1

case=7
input=7
output=Recursion result: 13
fib Recur count: 41
Memoization result: 13
fib Mem count: 13
fib DP: [0, 1, 1, 2, 3, 5, 8, 13]
Tabulation result: 13
fib DP count: 1

case=8
input=8
output=Recursion result: 21
fib Recur count: 67
Memoization result: 21
fib Mem count: 15
fib DP: [0, 1, 1, 2, 3, 5, 8, 13, 21]
Tabulation result: 21
fib DP count: 1

case=9
input=9
output=Recursion result: 34
fib Recur count: 109
Memoization result: 34
fib Mem count: 17
fib DP: [0, 1, 1, 2, 3, 5, 8, 13, 21, 34]
Tabulation result: 34
fib DP count: 1

case=10
input=10
output=Recursion result: 55
fib Recur count: 177
Memoization result: 55
fib Mem count: 19
fib DP: [0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55]
Tabulation result: 55
fib DP count: 1
*/
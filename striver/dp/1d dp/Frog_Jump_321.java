import java.util.Arrays;
import java.util.Scanner;

public class Frog_Jump_321 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int heights[] = new int[n];
        for (int k = 0; k < n; k++) heights[k] = sc.nextInt();
         // brute is too slow for big n
        System.out.println("Brute: " + jump(0, 0, 0, heights));

        int dp[] = new int[n];
        Arrays.fill(dp, -1);
        System.out.println("Memo: " + memoJump(0, 0, heights, dp));
        System.out.println("Tabulation: " + tabJump(heights));
        System.out.println("Space optimized: " + spaceJump(heights));
        sc.close();
    }

    // 1. Brute: your code
    static int jump(int i, int j, int energy, int heights[]) {
        if (j >= heights.length) return Integer.MAX_VALUE; // aslu possible kani step kada 
        energy += Math.abs(heights[i] - heights[j]);
        if (j == heights.length - 1) return energy;
        i = j;
        return Math.min(jump(i, i + 1, energy, heights),
                        jump(i, i + 2, energy, heights));
    }
    static int mempojump(int i, int j , int heights [] ,int dp []){
        if (dp[j] != -1)  return dp[j];
        if(j >= heights.length) return Integer.MAX_VALUE;
       
    }
}
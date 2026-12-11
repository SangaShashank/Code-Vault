//  fibinaociii 
import java.util.*;
public class fib{
    public static void main (String args[]){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        System.out.println(normal_rec(n));
        int fib_memo [] = new int[n+1]; // memoziation kosam 
        int fib_tab [] = new int[n+1]; // tabulation kosam 
        // n +1 enduku anntey fib terms 0 nunchi start ayitai kada 
        System.out.println(memo_dp(n, fib_memo)); 
        System.out.println(tab_dp(n, fib_tab)); 
        System.out.println(deeps(n)); 
    }
    public static int normal_rec(int n ){
        if(n == 0 || n == 1) return n;
        return normal_rec(n-2) + normal_rec(n-1);
    }
    public static int memo_dp(int n , int fib_memo[]){
        if(fib_memo[n]!= 0) return fib_memo[n]; // memoization happening here
        if(n == 1 || n == 0) return n;
        fib_memo[n] = memo_dp(n-2, fib_memo) + memo_dp(n-1, fib_memo);
        return fib_memo[n];  // first calculating , storing and returing 
    }
    public static int tab_dp(int n ,int fib_tab[]){
        if (n == 0 || n == 1) return n ; // if it is not present it creates array out of bounds exception 
        // if you want to understand ask ai y it is happenening 
        fib_tab[0] = 0; fib_tab[1] = 1; // bases first kada 
        for (int i=2;i<=n;i++) fib_tab[i] = fib_tab[i-1] + fib_tab[i-2];
        return fib_tab[n];
    }
    public static int deeps(int n ){
        int a = 0, b = 1;
        int c = 0;
        if (n == 0 || n == 1) return n;
        for (int i = 2;i<=n;i++){
           c = a+b;
            a = b;
            b = c; 
            // b =c and  a = b ; ila raste tappu , ep ep cheayku think correctly if u get doubt 

        }
        return c ;
    }
}
//https://claude.ai/share/cebfcb73-d921-4b7c-8494-f8afa88e5886
/*import java.util.*;
public class oorikey {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int graph [][] = new int[n][n];
        for (int i = 0;i<n;i++){
            for (int j = 0;j<n;j++){
                graph[i][j] = s.nextInt();

            }
        }
    System.out.print(Arrays.toString(prims(graph,n)));
}
public static int[] prims (int graph[][], int n){
    boolean visited[] = new boolean[n];
    int mst [] = new int[n];
    int parent [] = new int[n];
    for (int i=0;i<n;i++) mst[i] = Integer.MAX_VALUE;
    mst[0] = 0;
    parent[0] = -1;
    int total = 0;
    for (int i=0;i<n;i++){
    int u = min_mst_vertex(graph,mst,visited,n);
    if (u == -1) return mst;
    visited[u] = true;
    if (parent[u] !=-1) System.out.println(parent[u] +"- " + u + " ->" + mst[u]);
    for (int v=0;v<n;v++){
        if (!visited[v] && graph[u][v]!= 0 && mst[v]>graph[u][v]) {
            mst[v] = graph[u][v];
            parent[v] = u;
     }
    }
     total += mst[u];
}
System.out.println(total);
return mst;
}

public static int min_mst_vertex(int graph[][], int mst[], boolean visited[], int n){
    int min_mst = Integer.MAX_VALUE;
    int min_vertex = -1;
    for (int i=0;i<n;i++){
        if (!visited[i] && min_mst>mst[i]){
            min_vertex = i;
            min_mst=mst[i];
        }
    }

return min_vertex;
}}
*/
/*import java.util.*;
public class ooikey{
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int e = s.nextInt();
        int graph [][] = new int[n][n];
        for (int i=0;i<n;i++){
            for(int j=0;j<n;j++) graph[i][j] = 0;
        }
        for (int i=0;i<e;i++){
            int u = s.nextInt(); int v = s.nextInt(); int w = s.nextInt();
            graph[u][v] = w;
        }
    System.out.println(Arrays.toString(d(graph,n)));
    }
    public static int[] d (int graph[][] , int n){
        int dist[] = new int [n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        boolean visited[] = new boolean [n];
        dist[0] = 0;
        for (int i=0;i<n;i++){
            int u = min_dist_vertex(graph,visited,dist,n);
            if (u== -1) return dist;
            visited[u] = true;
            for (int v = 0;v<n;v++){
                if(!visited[v] && graph[u][v] != 0 && dist[v]>dist[u] + graph[u][v]){
                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }
        return dist;

    }
    public static int min_dist_vertex (int graph[][], boolean visited[], int dist[],int n){
        int best_index = -1, best_dist = Integer.MAX_VALUE;
        for (int i=0;i<n;i++){
            if (!visited[i] && dist[i]< best_dist){
                best_index = i;
                best_dist = dist[i];
            }
        }
        return best_index;
    }
}*/
/*import java.util.*;
public class oorikey{
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int e = s.nextInt();
        int edge[][] = new int[e][3];
        for (int i=0;i<e;i++){
           for (int j=0;j<3;j++){
            edge[i][j] = s.nextInt();
           }
        }
    System.out.println(krs(edge,n,e));
    }
    public static int krs(int edge[][], int n,int e){
        Arrays.sort(edge,(a,b) -> a[2]-b[2] );
        int taken = 0;
        int total = 0 ;
        int parent[] = new int [n];
       for (int i = 0; i < n; i++)
    parent[i] = i;
        for (int i=0;i<e && taken < n-1; i++ ){
            int a = find(parent,edge[i][0]);
            int  b = find(parent,edge[i][1]);
            if (a!=b){
                union(parent , a,b);
                System.out.println(edge[i][0] +" - " + edge[i][1] + " -> " + edge[i][2]);
                total += edge[i][2];
                taken ++ ;    
            }
        }
        return total;
    }
    public static int find(int parent [], int x){
        while(parent[x]!=x ) x = parent[x];
        return x;
    }
    public static void union(int parent[], int a, int b ){
        parent[a] = b;
    }
}*/
import java.util.*;
public class practice  {
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int wt [] = new int[n];
        int profit [] = new int [n];
        for (int i=0;i<n;i++){
            wt[i] = s.nextInt();
        }
        for (int i=0;i<n;i++){
            profit[i] = s.nextInt();
        }
        int max_cap= s.nextInt();
       System.out.println(solve(0,max_cap,max_cap, n, profit, wt));
    }
    public static int solve(int i, int cap, int max_cap, int n, int profit [], int wt[]){
        if (i == n) return 0;
        int leave = solve(i+1,cap, max_cap,n, profit, wt);
        int take = 0;
        if (wt[i]<= cap) take =  profit[i] + solve(i+1, cap-wt[i], max_cap,n,profit,wt);
        return Math.max(take,leave);
    }
}
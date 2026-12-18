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
/*import java.util.*;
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
 */
/*import java.util.*;
public class kdsjf{
    public static void main(String args[]){
        Scanner s = new Scanner (System.in);
        int n = s.nextInt();
        int arr [] = new int [n];
        for (int i=0;i<n;i++) arr[i] = s.nextInt();
        merge_sort(arr,0,n-1);
        for (int i=0;i<n;i++) System.out.print(arr[i] + " ");
    } 
    public static void merge_sort(int arr[], int low , int high ){
        Arrays.sort(arr);
        if (low > high){
            int mid = low + (high - low )/2;
            merge_sort(arr,low,mid);
            merge_sort(arr,mid+1,high);
            merge(arr,low,mid,high );
        }
        return;

    }
    public static void merge(int arr[], int low , int mid , int high ){
        ArrayList<Integer> temp  = new ArrayList<>();
        int left = low , right = mid+1;
        while(left <= mid && right <= high){
           if(arr[left]<= arr[right]) temp.add(arr[left++]);
           else temp.add(arr[right++]);
        }
        // left overs 
        while(left<= mid ) temp.add(arr[left++]);
        while(right <= high ) temp.add(arr[right++]);
        // imp copy back 
        for (int i = 0;i<temp.size();i++){
            arr[low +i] = temp.get(i);
        }

    }
}*/
/*import java.util.*;
public class adsjf{
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int arr[] = new int [n];
        for(int i=0;i<n;i++) arr[i] = s.nextInt();
        quick_sort(arr,0,n-1);
        for(int i=0;i<n;i++) System.out.print(arr[i] + " ");
    }
    public static void quick_sort(int arr[], int low , int high ){
        // cheating kosam
        Arrays.sort(arr);
        if (low > high ){ 
            int partition = quick_sort_actual(arr,low,high);
            quick_sort(arr, low, partition-1);
            quick_sort(arr,partition +1,high);

        }
        return;
    }
    public static int quick_sort_actual(int arr[], int low ,int high){
        int i = low, j = high;
        int pivot = arr[low];
        while(i<j){
            while(i<= high && arr[i]<= pivot) i++;
            while(j>= low && arr[j]> pivot ) j--;
            if(i<j){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;
        return j;
    }
}*/
/*import java.util.*;
public class p{
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++) arr[i] = s.nextInt();
        int target = s.nextInt();
        System.out.println(first(arr, target));
    }
    public static int first(int arr[], int target){
        int low = 0, high = arr.length - 1;
        int res = -1;
        while(low <= high){
            int mid = low + (high - low)/2;
            if (arr[mid] == target) {
                res = mid;
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }
        if (res == -1){
            return res;

        }
        return res+1; // one based index kosam
    }
}*/
/*import java.util.*;
public class p{
    public static void main (String args[]){
        Scanner s  = new Scanner(System.in);
        int n = s.nextInt();
        int e = s.nextInt();
        int graph[][] = new int[n][n];
        for (int i=0;i<n;i++) Arrays.fill(graph[i],Integer.MAX_VALUE); 
        for (int i=0;i<e;i++){
           // graph[s.nextInt()][s.nextInt()] = s.nextInt();
           // directed ki ok kani not for undited
           int u = s.nextInt(); int  v = s.nextInt(); int w = s.nextInt();
           graph[u][v] = w;
           graph[v][u] = w;
        }
        System.out.println(Arrays.deepToString(graph));
        System.out.println(prims(graph,n));
    }
    public static int prims(int graph[][], int n){
        int total = 0;
        int mst[] = new int[n];
        Arrays.fill(mst,Integer.MAX_VALUE);
        boolean visited [] = new boolean [n];
        mst[0] = 0;
        for(int i=0;i<n;i++){
        int u = min_mst_vertex(mst,visited,n);
        if(u == -1) return total;
        visited[u] = true;
        for (int v = 0;v<n;v++){
            if(!visited[v] && graph[u][v] != Integer.MAX_VALUE && graph[u][v]<mst[v] ){
                mst[v] = graph[u][v];
            }
        }
        total += mst[u];
        
    }
    return total;
    }
    public static int min_mst_vertex(int [] mst, boolean visited[], int n){
        int ans = -1, dist = Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(!visited[i] && mst[i]<dist){
                dist = mst[i];
                ans = i;
            }
        }
        return ans;
    }
}
*/
/*import java.util.*;
public class p{
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int e = s.nextInt();
        int graph[][] = new int [n][n];
        for(int i=0;i<n;i++) Arrays.fill(graph[i],Integer.MAX_VALUE);
        for (int i=0;i<e;i++) {
            int u = s.nextInt(); int v = s.nextInt(); int w = s.nextInt();
            graph[u][v] = w;
            graph[v][u] = w;
        }
        int source = s.nextInt();
        int res [] = d(graph,n, source);
        System.out.println(Arrays.toString(res));

    }
    public static int [] d(int graph[][], int n , int source){
        int min_d [] = new int [n];
        boolean visited [] = new boolean[n];
        Arrays.fill(min_d,Integer.MAX_VALUE);
        min_d[source] = 0;
        for(int i=0;i<n;i++){
            int u = min_vertex(min_d,visited,n);
            if(u == -1) return min_d;
            visited[u] = true;
            for(int v = 0;v<n;v++) {
                if(!visited[v] && graph[u][v]!= Integer.MAX_VALUE && min_d[v]> min_d[u]+graph[u][v]){
                    min_d[v]= min_d[u]+graph[u][v];
                }
            }
        }
        return min_d;
    }
    public static int min_vertex(int min_d[], boolean visited[], int n ){
        int ans = -1, mini = Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(!visited[i] && min_d[i]<mini){
                ans = i; mini = min_d[i];
            }
     
        }
        return ans;
    }
}*/
/*import java.util.*;
public class p{
    static boolean visited[];
    static int n;
    static int graph[][]; 
    //pratisari pass cheyakunnada 
    public static void dfs(int source){
        visited[source] = true;
        for(int i=0;i<n;i++) {
            if (!visited[i] && graph[i][source] == 1) dfs(i); // mana recursive call 
        }
    }
    public static boolean reachable(int source){
        visited = new boolean[n]; // needs new every time 
        dfs(source);
        for(int i=0;i<n;i++){
            if(!visited[i]) return false;
        }
        return true;
    }
    public static void main (String args[]){
        Scanner s = new Scanner(System.in);
        n = s.nextInt(); // decalrtion paina ayipindi kada 
        graph  = new int [n][n];
        for(int i=0;i<n;i++){
            for (int j =0;j<n;j++){
                graph[i][j] = s.nextInt();
            }
        }
        int source = s.nextInt();
        // bfs -> for printing all reachable
        boolean seen [] = new boolean[n];
        Queue <Integer> q = new LinkedList<>();
        q.add(source);
        seen[source] = true;
        while(!q.isEmpty()){
            int u = q.poll();
            System.out.print(u +" ");
            // show kosam aa traling space test case 
            for(int v = 0;v<n;v++){
                if(!seen[v] && graph[u][v] == 1){
                    q.add(v);
                    seen[v] = true;
                }
            }
        }
        // now dfs :
        boolean reached1 = reachable(source);
        // reverse cheayli (transpose )
        for (int i=0;i<n;i++){
            for(int j= i+1;j<n;j++){ //pakka i + 1 ee undali 
                int temp = graph[i][j];
                graph[i][j] = graph[j][i];
                graph[j][i] = temp;
            }
        }
        //erverse chesina tarvata checking :
        boolean reached2 = reachable(source);
        if (reached1 && reached2){
            System.out.println("CONNECTED");
        }
        else{
            System.out.println("NOT CONNECETED");
        }

    }
}*/
import java.util.*;
public class p{
    public static void bfs(int graph[][], int source,int n ){
        boolean seen [] = new boolean[n];
        Queue <Integer> q = new LinkedList<>();
        q.add(source);
        seen[source] = true;
        while(!q.isEmpty()){
            int u = q.poll();
            System.out.print(u +" ");
            // show kosam aa traling space test case 
            for(int v = 0;v<n;v++){
                if(!seen[v] && graph[u][v] == 1){
                    q.add(v);
                    seen[v] = true;
                }
            }
        }
    }
    public static void dfs(int graph[][], boolean visited[],int source ,int n ){
        visited[source] = true;
        for(int i=0;i<n;i++) {
            if(!visited[i] && graph[source][i]== 1) dfs(graph, visited ,i,n);
        }
    }
    public static boolean connected(int graph[][], int source, int n){
        boolean visited [] = new boolean[n];
        dfs(graph,visited,source,n);
        // check :
        // normal kuda rayavahu show kosam ila rasina : (just check is some is false anthey )
        for(boolean x : visited){
            if(!x) return false;
        }
       visited = new boolean[n]; // pakka reset cheayli 
       // orelse use visited2 use chesukoo inka better 
        // now reverse : do the transpose or new array 
        int rev [][]= new int [n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                rev[i][j] = graph[j][i];
            }
        }
        dfs(rev,visited,source,n);
        // check for reversed :
        for (int i=0;i<n;i++){
            if(!visited [i]) return false;
        }
        return true; // inni dati vaste true;
    }
    public static void main (String args[]){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt(); // decalrtion paina ayipindi kada 
        int graph[][]  = new int[n][n];
        for(int i=0;i<n;i++){
            for (int j =0;j<n;j++){
                graph[i][j] = s.nextInt();
            }
        }
        int source = s.nextInt();
        bfs(graph, source,n);
        if(connected(graph, source, n)){
            System.out.println("CONNECTED");

        }
        else {
            System.out.println("NOT CONNECETED");

        }
    }
}

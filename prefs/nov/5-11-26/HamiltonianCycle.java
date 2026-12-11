/*
N cities are connected through roads, the cities are numbered from 0 to N-1. 
The roadmaps are given as a grid of size N*N, roadmap[][], 
the grid contains 0 and 1 as values grid[i][j]=0, indicates no road 
between i to j cities, grid[i][j]=1, indicates a road between i and j cities.

You are given an integer N, and the roadmap[][]of size N*N.
Your task is to find that there exists a loop in the roadmap, such that 
there exists a route consists of all the cities eaxctly once and the 
last city in the route should be connected to first city of the same route directly.

If you found such route print the route, otherwise print "No Solution"

Input Format:
-------------
Line-1: An integer N, size of the chess board.
Next N lines: N space separated integers, 0 or 1.

Output Format:
--------------
Print any possible route or "No Solution".

Sample Input-1:
---------------
5
0 1 0 1 0
1 0 1 1 1
0 1 0 0 1
0 1 0 0 1
0 1 1 1 0

Sample Output-1:
----------------
0  3  4  2  1  0

Sample Input-2:
---------------
5
0 1 0 1 0
1 0 1 1 1
0 1 0 0 1
1 1 0 0 0
0 1 1 0 0

Sample Output-2:
----------------
No Solution

*/
import java.util.*;
public class HamiltonianCycle{
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int city[][]= new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                city[i][j] = s.nextInt();
            }
        }
        hamiltonian(city,n);
    }
    public static void hamiltonian(int city [][],int n){
        int path[] = new int[n];
        Arrays.fill(path,-1);
        path[0] = 0;
        if(hamiltoninan_actual(city,path,1,n)){
            for(int i=0;i<n;i++){
            System.out.print(path[i] + " ");
            }
            System.out.println(path[0]);
        }
        else{
            System.out.println("No Solution");
        }
    }
    public static boolean hamiltoninan_actual(int city [][], int path [], int pos, int n){
        if(pos==n){
            if(city[path[pos-1]][path[0]] == 1){ // last daniki first daniki connection unnda lada ani
                return true;
            }
            return false;
        }
        
        for(int v=1;v<n;v++){
            if(isSafe(city,path,pos,v,n)){
                path[pos] = v;
                if(hamiltoninan_actual(city,path,pos+1,n)){
                    return true; // after all recursive calls , this return true , that means cycle is formed 
                }
                path[pos] = -1;
            }
        }
        return false;
    }
    public static boolean isSafe(int city[][],int path[],int pos,int v,int n){
        if(city[path[pos-1]][v]!=1) return false; //aslu edge unnda leda ani check chestam 
        for(int i=0;i<n;i++){
            if(path[i] == v) return false;
    }
    return true;
}
}
// idi daa lab internal ki bati kottina code 
/*import java.util.*;
public class Hamiltonian {
    static boolean isSafe(int graph[][], int path[], int v, int pos) {
        if (graph[path[pos - 1]][v] == 0) return false;     // must be adjacent to previous vertex
        for (int i = 0; i < pos; i++) {
            if (path[i] == v) return false;                 // already used
        }
        return true;
    }
    static boolean solve(int graph[][], int path[], int pos, int n) {
        if (pos == n) {
            return graph[path[n - 1]][path[0]] == 1;        // last vertex must connect back to start
        }
        for (int v = 1; v < n; v++) {
            if (isSafe(graph, path, v, pos)) {
                path[pos] = v;                              // place
                if (solve(graph, path, pos + 1, n)) return true;
                path[pos] = -1;                             // backtrack
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int graph[][] = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                graph[i][j] = s.nextInt();
        int path[] = new int[n];
        Arrays.fill(path, -1);
        path[0] = 0;                                        // start from vertex 0
        if (solve(graph, path, 1, n)) {
            System.out.print("Hamiltonian Cycle: ");
            for (int i = 0; i < n; i++) System.out.print(path[i] + " ");
            System.out.println(path[0]);                    // come back to start
        } else {
            System.out.println("No Hamiltonian Cycle");
        }
    }
}
 */
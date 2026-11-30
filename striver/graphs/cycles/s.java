/*Given an undirected graph with V vertices labeled from 0 to V-1. The graph is represented using an adjacency list where adj[i] lists all nodes connected to node. Determine if the graph contains any cycles.

Note: The graph does not contain any self-edges (edges where a vertex is connected to itself).

Example 1:


Input: V = 6, adj= [[1, 3], [0, 2, 4], [1, 5], [0, 4], [1, 3, 5], [2, 4]]

Output: True

Explanation: The graph contains a cycle: 0 ->1 -> 2 -> 5 -> 4 -> 1.

Example 2:


Input: V = 4, adj= [[1, 2], [0], [0, 3], [2]]

Output: False

Explanation: The graph does not contain any cycles.*/
import java.util.*;
public class s {
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int arr[][] = new int [n][n];
        for (int i=0;i<n;i++){
            for (int j = 0;j<n;j++){
                arr[i][j] = s.nextInt();
            }
        }
        System.out.println(app1(arr,n));

    }
    public static boolean app1(int arr[][], int n){
        boolean visited [] = new boolean[n];
        for (int i =0;i<n;i++){
            if (!visited[i]){
                return bfs(arr, visited,n,i);
            }
        }
        return false;
    }
    public static boolean bfs(int arr[][], boolean []visited,int n, int source){
        Queue<Integer> q = new LinkedList<>();
        q.add(source);
        visited[source] = true;
        while(!q.isEmpty()){
            int u = q.pop();
            for (int i=0;i<n;i++){
                if (arr[u][i] == 1 && visited[i]== true)  return true;// can form a cycle 
                else if (arr[u][i] == 1 && !visited [i]) {
                    visited[i] = true;
                    q.add(i);
                }
            }
        return false;
        }
    }
}
/*Given a graph of V vertices numbered from 0 to V-1. 
Find the shortest distances between every pair of vertices in a given 
edge-weighted directed graph. The graph is represented as an adjacency matrix 
of size n x n. Matrix[i][j] denotes the weight of the edge from i to j. If 
matrix[i][j]=-1, it means there is no edge from i to j.

Example 1:
Input: matrix = [[0, 2, -1, -1],[1, 0, 3, -1],[-1, -1, 0, 1],[3, 5, 4, 0]]

Output: [[0, 2, 5, 6], [1, 0, 3, 4], [4, 6, 0, 1], [3, 5, 4, 0]] 

Explanation: matrix[0][0] is storing the distance from vertex 0 to vertex 0, the distance from vertex 0 to vertex 1 is 2 and so on.

Example 2:
Input: matrix = [[0,25],[-1,0]]

Output: [[0, 25],[-1, 0]]

Explanation: The matrix already contains the shortest distance. */
import java.util.*;
public class Floyd_Warshall{
    public static void main (String args[]){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int arr[][] = new int [n][n];
        for (int i=0;i<n;i++){
            for (int j = 0;j<n ;j++){
                arr[i][j] = s.nextInt();
                if(arr[i][j] == -1) arr[i][j] = Integer.MAX_VALUE;
            }
        }
        System.out.print(Arrays.deepToString(app1(arr, n)));
    }
    public static int [][] app1(int arr[][], int n ){
        for (int k = 0;k<n;k++){
            for (int i =0;i<n;i++){
                for (int j = 0;j<n;j++){
                    if (i!=j && arr[i][k] != Integer.MAX_VALUE && arr[k][j] != Integer.MAX_VALUE &&(arr[i][j]> arr[i][k]+arr[k][j])){
                        arr[i][j] = arr[i][k] + arr[k][j];
                    }
                }
            }
        }
        return arr;
    }
}
//https://claude.ai/share/aa561f5d-12f1-4bb6-b50a-066b5852ad99
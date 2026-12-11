// daa lab internal kosam batti kotiinam code 
import java.util.*;
public class GraphColoring {
    static boolean isSafe(int graph[][], int color[], int v, int c, int n) {
        for (int i = 0; i < n; i++) {
            if (graph[v][i] == 1 && color[i] == c) return false;   // neighbour has same color
        }
        return true;
    }
    static boolean solve(int graph[][], int color[], int v, int n, int m) {
        if (v == n) return true;                 // all vertices colored
        for (int c = 1; c <= m; c++) {
            if (isSafe(graph, color, v, c, n)) {
                color[v] = c;                    // assign
                if (solve(graph, color, v + 1, n, m)) return true;
                color[v] = 0;                    // backtrack
            }
        }
        return false;                            // no color works for this vertex
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int graph[][] = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                graph[i][j] = s.nextInt();
        int m = s.nextInt();
        int color[] = new int[n];                // 0 means not colored yet
        if (solve(graph, color, 0, n, m)) {
            for (int i = 0; i < n; i++)
                System.out.println("Vertex " + i + " -> Color " + color[i]);
        } else {
            System.out.println("No solution");
        }
    }

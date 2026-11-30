/*
Communication Network – Shortest Distance Between All Servers
Problem Statement:

A cloud computing organization operates N servers distributed across different data centers. 
The servers are connected through communication links, and each link has a communication delay.

The network is represented as a weighted directed graph, where servers are vertices and communication links are edges. 
The weight of an edge represents the communication delay between two servers.

The network administrator wants to determine the minimum communication delay between every pair of servers. 
Some servers may not have a direct connection, but they may communicate through intermediate servers.

The organization uses Floyd's algorithm to calculate the shortest distances between all pairs of servers. 
The algorithm considers each server as an intermediate vertex and updates the distance matrix whenever a shorter path is found.

Given the number of servers and their communication links, 
write a program to calculate the shortest distance between every pair of servers using Floyd's algorithm.

If no path exists between two servers, print INF.

Input Format:
- The first line contains two integers N and E, representing the number of servers and communication links.
- The next E lines contain three integers U, V and W, representing a directed communication link from server U to server V with delay W.
Output Format:

Print an N × N shortest-distance matrix.
- Print the shortest distance between two servers if a path exists.
- Print INF if no path exists.
- The distance from a server to itself must be 0.
Constraints:
- 1 ≤ N ≤ 100
- 0 ≤ E ≤ N × (N - 1)
- 1 ≤ U, V ≤ N
- U ≠ V
- 0 ≤ W ≤ 100000
The graph is directed and edge weights are non-negative. If multiple edges exist between the same pair of servers, consider the smallest weight.

Sample Input 1:
4 5
1 2 5
1 3 10
2 3 3
2 4 7
3 4 1


Sample Output 1:
0 5 8 9
INF 0 3 4
INF INF 0 1
INF INF INF 0


Sample Input 2:
4 4
1 2 4
2 3 2
3 4 5
1 4 20


Sample Output 2:
0 4 6 11
INF 0 2 7
INF INF 0 5
INF INF INF 0


*/

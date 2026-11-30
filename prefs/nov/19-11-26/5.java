/*
Water Pipeline Network – Minimum Pipeline Installation Cost
Problem Statement:

A municipal water supply department wants to establish a pipeline network connecting N residential zones to a central water distribution system.

Each residential zone is represented as a vertex in an undirected weighted graph. A possible pipeline connecting two zones is represented as an edge, 
and its weight indicates the installation cost of that pipeline.

The department wants to ensure that every residential zone receives water through the connected pipeline network while minimizing the overall installation cost.

To achieve this, the department uses Kruskal's Minimum Spanning Tree algorithm.

The algorithm first sorts all possible pipeline connections in ascending order of installation cost. 
It then selects the cheapest available pipeline that does not create a cycle in the existing network. 
A Disjoint Set (Union-Find) data structure is used to determine whether two zones already belong to the same connected component.

The process continues until N - 1 pipelines are selected or no more valid connections are available.

Given the number of residential zones and possible pipeline connections, 
write a program to calculate the minimum total pipeline installation cost using Kruskal's algorithm.

If all residential zones cannot be connected, print MST not possible.

Input Format:
- The first line contains two integers N and E, representing the number of residential zones and possible pipeline connections.
- The next E lines contain three space-separated integers U, V and W, representing a pipeline connecting zones U and V with installation cost W.
Output Format:

If a spanning tree exists, print:

Minimum Cost = <total cost>

Otherwise, print:

MST not possible

Constraints:
- 1 ≤ N ≤ 1000
- 0 ≤ E ≤ N × (N - 1) / 2
- 1 ≤ U, V ≤ N
- U ≠ V
- 1 ≤ W ≤ 100000
The graph is undirected. Multiple edges between the same pair of vertices are allowed. For N = 1, the minimum spanning tree cost is 0.

Sample Input 1:
6 8
1 2 7
1 3 9
2 3 5
2 4 8
3 4 6
3 5 10
4 5 4
5 6 3


Sample Output 1:
Minimum Cost = 25


Sample Input 2:
5 6
1 2 2
2 3 3
3 4 4
4 5 5
1 5 20
2 5 10


Sample Output 2:
Minimum Cost = 14


*/
/*
Campus Tour Planning – Hamiltonian Cycle Detection
Problem Statement:

A university administration plans to organize a campus inspection tour for its maintenance team. 
The campus contains N important locations, such as academic blocks, laboratories, libraries, hostels, and administrative buildings.

The locations are represented as vertices in an undirected graph. A path between two locations 
is represented by an edge, indicating that a direct route exists between them.

The inspection team wants to visit every location exactly once and return to the starting location to complete the tour.

The route planning system uses the backtracking technique to determine whether a Hamiltonian cycle exists. Starting from location 1, 
it explores possible adjacent locations while ensuring that no location is visited more than once. After visiting all locations, 
it checks whether the last location is connected to the starting location.

Given the number of locations and the connections between them, 
write a program to determine whether a Hamiltonian cycle exists in the campus network.

Input Format:
- The first line contains two integers N and E, representing the number of locations and connecting routes.
- The next E lines contain two integers U and V, representing an undirected route between locations U and V.
Output Format:

If a Hamiltonian cycle exists, print:

Hamiltonian cycle exists

Otherwise, print:

Hamiltonian cycle does not exist

Constraints:
- 3 ≤ N ≤ 10
- 0 ≤ E ≤ N × (N - 1) / 2
- 1 ≤ U, V ≤ N
- U ≠ V
The graph is undirected. Multiple edges between the same pair of vertices are allowed.

Sample Input 1:
5 6
1 2
2 3
3 4
4 5
5 1
1 3


Sample Output 1:
Hamiltonian cycle exists


Sample Input 2:
5 5
1 2
2 3
3 4
4 5
1 5


Sample Output 2:
Hamiltonian cycle exists
*/
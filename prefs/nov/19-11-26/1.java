/*Examination Scheduling (19-11-26):
Examination Scheduling – Conflict-Free Slot Assignment
Problem Statement:

A university examination department needs to schedule examinations for N courses using a limited number of time slots.

Some courses have common students and therefore cannot be scheduled in the same time slot. 
These conflicts are represented as an undirected graph, where each course is a vertex and an edge between two courses indicates 
that they cannot be scheduled simultaneously.

The examination department has a maximum of M available time slots. It wants to assign a time slot to every course 
such that no two conflicting courses are assigned the same slot.

The scheduling system uses the backtracking graph coloring algorithm. It assigns colors (time slots) to vertices one at a time 
and checks whether the assigned color conflicts with any already colored adjacent vertex. If a conflict occurs, it tries another color. 
If no valid color can be assigned, it backtracks and changes the earlier assignments.

Given the number of courses, conflicts, and available time slots, write a program to determine whether a valid examination schedule 
can be generated using at most M colors.

Input Format:
- The first line contains three integers N, E and M, representing the number of courses, the number of conflicts, and 
the maximum number of available time slots.
- The next E lines contain two integers U and V, representing a conflict between courses U and V.
Output Format:

If a valid schedule can be generated, print:

Coloring possible

Otherwise, print:

Coloring not possible

Constraints:
- 1 ≤ N ≤ 10
- 0 ≤ E ≤ N × (N - 1) / 2
- 1 ≤ M ≤ N
- 1 ≤ U, V ≤ N
- U ≠ V
The graph is undirected. Multiple edges between the same pair of vertices are allowed.

Sample Input 1:
4 5 3
1 2
1 3
1 4
2 3
3 4


Sample Output 1:
Coloring possible


Sample Input 2:
4 6 2
1 2
1 3
1 4
2 3
2 4
3 4


Sample Output 2:
Coloring not possible
*/
/*
A college has N students, numbered from 0 to N-1. Some students are directly 
connected because they are friends. If two students are connected directly or
indirectly through other friends, they belong to the same friend group. For 
example, if student 0 is friends with student 1, and student 1 is friends with 
student 2, then students 0, 1, and 2 belong to the same friend group. The college 
wants to determine how many separate friend groups exist among all the students.
Write a Java program using Breadth First Search (BFS) to find the number of separate
friend groups (connected components) in the college.
Note: Students are numbered from 0 to N-1. A value of 1 in the matrix indicates
that two students are directly connected, while 0 indicates that there is no direct 
connection.

Input Format:
Read the number of students N. 
Read the friendship information as an adjacency matrix. 

Output Format:
Number of Student Groups

Sample Input 1: 7
0 1 0 0 0 0 0
1 0 1 0 0 0 0
0 1 0 0 0 0 0
0 0 0 0 1 0 0
0 0 0 1 0 0 0
0 0 0 0 0 0 1
0 0 0 0 0 1 0
Sample Output 1: 3
Friend groups: {0,1,2}, {3,4}, {5,6}

Sample Input 2: 8
0 1 0 0 0 0 0 0
1 0 1 0 0 0 0 0
0 1 0 0 0 0 0 0
0 0 0 0 1 1 0 0
0 0 0 1 0 0 0 0
0 0 0 1 0 0 1 0
0 0 0 0 0 1 0 0
0 0 0 0 0 0 0 0
Sample Output 2: 3
Friend groups: {0,1,2}, {3,4,5,6}, {7}
*/
/*
A college is conducting a student council election. Each vote contains the ID 
number of the candidate chosen by a student. The election committee wants to
identify all candidates who received votes from more than one-third of the students.
These candidates are considered highly popular candidates. For example, if there
are 6 students, a candidate must receive more than 6 / 3 = 2 votes, meaning at 
least 3 votes, to be included in the result.
Write a Java program to find all candidate IDs that received more than n / 3 
votes using an integer array of size n.
Note: The result can contain at most two different candidate IDs, because no 
more than two elements can each occur more than n / 3 times.

Input Format:
1.	Read the number of students n. 
2.	Read the candidate ID selected by each student. 
Output Format:
Display all such candidate IDs. 

Sample Input1
3
3 2 3
Sample Output1
[3]

Sample Input 2
6
1 2 1 3 1 2
Sample Output 2
[1]
Here, candidate 1 received 3 votes, which is more than 6 / 3 = 2.

Sample Input 3
8
1 2 1 2 1 2 3 4
Sample Output:
[1, 2]
*/
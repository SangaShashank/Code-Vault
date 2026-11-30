/*
Warehouse Inventory – Minimum and Maximum Product Weight
Problem Statement:

A logistics warehouse receives N packages from different suppliers. 
Each package has a positive integer weight recorded during the quality inspection process.

Before arranging the packages for storage, the warehouse manager needs to identify the lightest and heaviest packages in the received batch.

To perform this operation efficiently, the warehouse system uses a divide-and-conquer strategy. 
The list of package weights is repeatedly divided into two nearly equal parts. 
The minimum and maximum weights of each part are determined independently and then combined to obtain the overall minimum and maximum weights.

Given the weights of N packages, write a program to find the minimum and maximum package weights using the divide-and-conquer approach.

Input Format:
- The first line contains an integer N, representing the number of packages.
- The next line contains N space-separated integers representing package weights.
Output Format:

Print the minimum and maximum package weights in the following format:

Minimum Weight = <minimum>

Maximum Weight = <maximum>

Constraints:
- 1 ≤ N ≤ 100000
- 1 ≤ package weight ≤ 1000000000
Sample Input 1:
6
42 17 8 33 5 21


Sample Output 1:
Minimum Weight = 5
Maximum Weight = 42


Sample Input 2:
7
15 4 15 9 4 20 1


Sample Output 2:
Minimum Weight = 1
Maximum Weight = 20

*/
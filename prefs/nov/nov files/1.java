/*
A cinema has different seat categories identified by single letters. The 
categories are stored in a sorted array in non-decreasing alphabetical order. 
A customer provides a preferred seat category represented by a character target.
The cinema system needs to find the smallest seat category that comes alphabetically 
after the customer's preferred category. If there is no category alphabetically greater
than the target, the system should wrap around and return the first category in the array.
Write a Java program to find the smallest seat category that is lexicographically 
greater than the given target character.
Note: The array is already sorted in non-decreasing order and contains at least 
two different characters.

Input Format:
1.	Read the number of seat categories. 
2.	Read the sorted array of characters representing the available seat categories. 
3.	Read the customer's preferred category target. 
Output Format:
Find the smallest character that is strictly greater than target. If no such character exists, return the 
first character in the array. 

Sample Input1:
3
c f j
a
Sample Output1:
c
Explanation: c is the smallest category alphabetically greater than a.

Sample Input2:
3
c f j
c
Sample Output2:
f
Explanation: c is not greater than c, so the next greater category is f.

Sample Input3:
4
x x y y
z
Sample Output3:
x
Explanation: There is no category greater than z, so the system wraps around and returns the first category, x.


*/
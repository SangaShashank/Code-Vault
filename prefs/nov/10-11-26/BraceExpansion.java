/*
Naresh loves building secret word machines.
He writes compact expressions like [ab,cd]x[y,z] and challenges his friends to 
expand them into every possible word the machine can make. 
Each pair of square brackets means pick one option,
and when you place parts next to each other, you glue them together. 
Sometimes Naresh even nests choices inside choices — 
like [[a,b],[b,c]] — and expects a clean, sorted list of all resulting words. 
Your job: read Naresh’s expression and print all distinct words it can produce, in lexicographical order.

You are given a string expression EXP that encodes a set of words using concatenation and choices:
    * A literal is one or more lowercase letters [a–z].
    * A group is written as [ alt1,alt2,… ] and means choose exactly one alternative.
    * Each alternative 'alti' is itself a full expression (so groups can be nested).
    * The overall expression is the concatenation of consecutive literals and/or groups.
    * Optional whitespace may appear anywhere and should be ignored.

Generate all distinct strings represented by EXP and print them in lexicographical order.

NOTE: 
Expression consist of lowercase alphabets, comma, and square brackets only.

Input Format:
-------------
Line-1: A string EXP, expression.

Output Format:
--------------
Line-1: A list of the generated strings in lexicographical order, formed from the expression.

Sample Input-1:
---------------
[b]c[e,g]k

Sample Output-1:
----------------
[bcek, bcgk]


Sample Input-2:
---------------
[a,b][c,d]

Sample Output-2:
----------------
[ac, ad, bc, bd]

Sample Input-3:
---------------
[xyz]a[b,c]

Sample Output-3:
----------------
[xyzab, xyzac]

Sample Input-4:
---------------
[[a,b],[b,c]]

Sample Output-4:
----------------
[a, b, c]

*/
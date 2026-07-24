# COSC2299 Tutorial 1 Bubblesort

The Tasks
1) Use a maven structure for your project (i.e., code directory is src/main/java/<your 
package(s)>/BubbleSort.java).
2) Implement the algorithm in a Class named BubbleSort.
3) Implement the bubble sort algorithm in java in a method called sort a take an array of Integers (i.e. 
Interger[]).
4) The method should return a sorted array.
5) Create a Class App that uses the Sort class to sort the following arrays and prints the results to the 
console.
a) 70,61,72,83,38
b) 7,2,76,4,99
c) 28,9,13,78,19
d) 68,84,41,62,18
e) 37,57,40,13,50

The Pseudocode Of Bubblesort
procedure bubbleSort(A : list of sortable items)
 n := length(A)
 for i from 0 to N-1 do
 for j from 0 to N-i-1 do
 if a[j]>a[j+1] then
 swap(a[j], a[j+1])
 endif
 endfor
 endfor
end procedure

To run the Java program, use Maven and Command Prompt and the following line:
mvn compile exec:java

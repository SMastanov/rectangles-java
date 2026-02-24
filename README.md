\# Rectangles Problem — Java Solution



\## 📌 Problem Description



Given `n` unit squares (1×1), determine how many distinct rectangles can be formed.



\### Rules:

\- Squares cannot overlap.

\- Rectangles must have integer side lengths.

\- Rotated rectangles are considered the same (a×b = b×a).

\- We can use \*\*at most\*\* `n` squares.



\### Input

A single integer:



1 ≤ n ≤ 10^9



\### Output

Print the total number of distinct rectangles that can be formed.



---



\## 🧠 Key Insight



A rectangle formed from unit squares must have dimensions:



a × b



Where:

\- a ≤ b (to avoid double counting rotated rectangles)

\- a \* b ≤ n



For a fixed `a`, valid `b` values are:



b ∈ \[a, floor(n / a)]



Number of rectangles for each `a`:



floor(n / a) - a + 1



Final answer:



Σ ( floor(n / a) - a + 1 )  

for a = 1 to floor(sqrt(n))



---



\## ⚡ Algorithm



1\. Iterate `a` from `1` to `sqrt(n)`

2\. Add `(n / a) - a + 1` to the result

3\. Print the result



\### Time Complexity

O(√n)



\### Memory Complexity

O(1)



Efficient even for n = 10^9.



---



\## 💻 Implementation (Java)



```java

import java.util.\*;



public class Main {

&nbsp;   public static void main(String\[] args) {

&nbsp;       Scanner sc = new Scanner(System.in);

&nbsp;       long n = sc.nextLong();



&nbsp;       long ans = 0;

&nbsp;       for (long a = 1; a \* a <= n; a++) {

&nbsp;           ans += (n / a) - a + 1;

&nbsp;       }



&nbsp;       System.out.println(ans);

&nbsp;   }

}


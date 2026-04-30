# Assignment 3: Sorting and Searching Algorithm Analysis

## Project Overview

In this project, I implemented several sorting and searching algorithms in Java and analyzed how they perform in practice. The main purpose was not only to write the code, but also to understand how algorithm efficiency changes depending on input size and data structure.

I worked with arrays of different sizes and tested how long each algorithm takes to complete its task. This allowed me to compare theoretical complexity with real execution time and see how these concepts are applied in actual programming.

## Algorithms Used

In this project, I used three algorithms: Bubble Sort, Merge Sort, and Linear Search.

Bubble Sort is a basic sorting algorithm that works by comparing neighboring elements and swapping them if they are in the wrong order. This process repeats multiple times until the array becomes sorted. Although the logic is simple and easy to understand, the algorithm is not efficient because it requires many comparisons, especially for large arrays. Its time complexity is O(n²), which means the running time increases very quickly as the array size grows.

Merge Sort is a more advanced sorting algorithm based on dividing the array into smaller parts. Each part is sorted separately and then combined back together. This approach makes the algorithm much faster and more efficient. Its time complexity is O(n log n), which allows it to handle large datasets much better than Bubble Sort. Even though the implementation is more complex, the performance is significantly improved.

Linear Search is a simple searching algorithm that goes through the array one element at a time until it finds the target value. It works on any type of array, whether sorted or not. However, it can be slow if the array is large or if the element is located near the end. Its time complexity is O(n).

## Experimental Setup

To evaluate the performance of the algorithms, I created arrays of different sizes. I used small arrays with 10 elements, medium arrays with 100 elements, and large arrays with 1000 elements. This helped me understand how each algorithm behaves as the data size increases.

I also tested two types of input data. In the first case, the arrays were filled with random values. In the second case, the arrays were already sorted. This comparison was important because some algorithms perform differently depending on the initial order of the data.

To measure execution time, I used the System.nanoTime() method. This method provides precise timing and allowed me to compare how long each algorithm takes to run.

## Results

After running multiple tests, I observed clear differences between the algorithms. Merge Sort consistently performed faster than Bubble Sort, especially on medium and large arrays. Bubble Sort was only fast when the array size was very small, but its performance became much worse as the size increased.

Linear Search worked correctly in all cases, but the time it took depended on the position of the element being searched. If the element was near the beginning, the search was fast, but if it was near the end, it took longer.

When I tested sorted arrays, Bubble Sort showed slightly better performance compared to random arrays, but it was still much slower than Merge Sort.
## Analysis

The results clearly show that algorithm efficiency is strongly affected by input size. As the number of elements increases, inefficient algorithms like Bubble Sort become much slower, while efficient algorithms like Merge Sort remain stable.

The behavior of the algorithms matches their theoretical time complexity. Bubble Sort has quadratic complexity, which explains why it performs poorly on large arrays. Merge Sort has logarithmic behavior combined with linear merging, which makes it much faster overall.

This experiment helped me understand that choosing the right algorithm is very important, especially when working with large amounts of data.
## Searching Analysis

Linear Search is easy to implement and works in all cases, but it is not efficient for large datasets. A better alternative is Binary Search, which has much faster performance. However, Binary Search can only be used when the array is sorted.

The reason Binary Search requires a sorted array is that it divides the array into two parts and eliminates half of the elements in each step. This would not work correctly if the data is not ordered.

## Reflection

This project helped me understand the practical importance of algorithms and their efficiency. I learned that even though some algorithms are simple and easy to write, they may not be suitable for real applications.

I also realized that theoretical concepts like Big-O notation are very useful because they accurately describe how algorithms behave as input size increases.

One of the challenges I faced was organizing the code into multiple classes and making sure everything worked together correctly. However, this improved my understanding of object-oriented programming and made my code more structured.

Overall, this project gave me a clearer understanding of how different algorithms work and why efficiency matters in programming.
## Conclusion

In conclusion, this project showed that algorithm choice is very important. Simple algorithms like Bubble Sort are easy to implement but not efficient for large data.

More advanced algorithms like Merge Sort provide much better performance and are more suitable for real applications.

This experiment helped me better understand how algorithms work and how their efficiency affects program performance.
## Screenshots

## Screenshots

Program output:

![Output](docs/screenshots/result.jpg)
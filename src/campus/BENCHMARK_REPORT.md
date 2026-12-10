# Sorting Algorithm Benchmark Report

**Campus Emergency Response and Resource Dispatch System**

## 1. Introduction

The purpose of this benchmark is to compare the performance of **Merge Sort** and **Quick Sort** using different dataset sizes.

We measured how long each algorithm takes to sort the same set of numbers. This helps us understand which algorithm performs faster as the amount of data increases.

## 2. Objectives

The objectives of this benchmark are:

- To understand the performance of Merge Sort and Quick Sort.
- To compare their execution times using different dataset sizes.
- To ensure that both algorithms sort the same data.
- To determine which algorithm performs faster during our testing.

## 3. Methodology

We tested both sorting algorithms using three dataset sizes:

| Dataset | Number of Elements |
|---|---:|
| Small | 1,000 |
| Medium | 10,000 |
| Large | 50,000 |

**Testing procedure:**

1. Generate an array of random integers.
2. Create a separate copy of the array for each sorting algorithm.
3. Run each algorithm **5 times** per dataset size.
4. Measure execution time using `System.nanoTime()`.
5. Calculate the average execution time in milliseconds.
6. Check whether the arrays were sorted correctly.

The time used to copy the arrays was not included in the sorting measurements.

## 4. Benchmark Results

The following results were obtained from running `SortingBenchmark.java`.

| Dataset Size | Merge Sort (ms) | Quick Sort (ms) | Faster Algorithm |
|---|---:|---:|---|
| 1,000 | 0.1635 | 0.0988 | Quick Sort |
| 10,000 | 1.6850 | 0.8632 | Quick Sort |
| 50,000 | 7.5661 | 3.4645 | Quick Sort |

**Note:** Lower execution time means faster performance.

## 5. Analysis

### Dataset 1 — 1,000 Elements

Merge Sort completed the sorting process in **0.1635 ms**, while Quick Sort took **0.0988 ms**.

Quick Sort was faster for this dataset.

### Dataset 2 — 10,000 Elements

Merge Sort took **1.6850 ms**, while Quick Sort took **0.8632 ms**.

Both algorithms required more time compared to the smaller dataset, but Quick Sort was still faster.

### Dataset 3 — 50,000 Elements

Merge Sort took **7.5661 ms**, while Quick Sort took **3.4645 ms**.

Quick Sort performed better again. The difference in execution time was larger for this dataset.

### Overall Analysis

Based on our results, **Quick Sort was faster than Merge Sort for all three dataset sizes**.

As the number of elements increased, the execution time of both algorithms also increased.

However, these results only represent our benchmark run. Actual performance can vary depending on the input data, program implementation, and computer being used.

## 6. Time and Space Complexity

| Algorithm | Average Time | Worst Time | Additional Space |
|---|---|---|---|
| Merge Sort | O(n log n) | O(n log n) | O(n) |
| Quick Sort | O(n log n) | O(n²) | O(log n) average |

Merge Sort provides consistent O(n log n) time complexity but requires additional memory when merging arrays.

Quick Sort usually performs efficiently, but its worst-case time complexity can become O(n²), depending on the pivot selection and arrangement of the input data.

## 7. Conclusion

The benchmark successfully compared Merge Sort and Quick Sort using datasets containing 1,000, 10,000, and 50,000 elements.

Both algorithms correctly sorted the generated data.

Based on our measured results, **Quick Sort had the lower average execution time in every dataset tested**.

This experiment helped us understand the importance of choosing efficient sorting algorithms when working with large amounts of data.

## 8. Software and Tools Used

- Java Programming Language
- Visual Studio Code
- Java `System.nanoTime()`
- Java `Random` class
- Java Development Kit (JDK)

---

**Project:** Campus Emergency Response and Resource Dispatch System

**Benchmark Scope:** Merge Sort and Quick Sort

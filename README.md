# Assignment 2: Algorithmic Analysis and Peer Code Review

This repository contains the implementation of two advanced sorting algorithms: **Shell Sort** and **Heap Sort**. The project aims to analyze their performance, conduct algorithmic analysis, and provide empirical validation through benchmarking.


## Introduction

This project is part of an academic assignment where we implement two advanced sorting algorithms, **Shell Sort** and **Heap Sort**. The goal is to analyze and compare their performances by conducting theoretical complexity analysis and measuring the time complexity for different input sizes.

In this project:
- **Shell Sort** uses multiple gap sequences for efficient sorting.
- **Heap Sort** sorts data using a binary heap, offering a stable O(n log n) time complexity.

## Algorithms

### Shell Sort
Shell Sort is an optimization of insertion sort that allows the comparison and shifting of elements far apart using a gap sequence. It reduces the number of movements and increases efficiency compared to the regular insertion sort.

### Heap Sort
Heap Sort is a comparison-based sorting algorithm that uses a binary heap to organize the data. It first builds a max-heap from the input array and repeatedly extracts the maximum element, swapping it with the last element of the heap.

## Asymptotic Complexity Analysis

### Shell Sort:
- **Worst-case**: Θ(n²) when using a standard gap sequence (e.g., Shell’s original sequence).
- **Best-case**: Θ(n log n) with optimized gap sequences such as Sedgewick’s sequence.
- **Average-case**: Θ(n^(3/2)) with arbitrary gap sequences.

### Heap Sort:
- **Worst-case**: Θ(n log n) for all cases, since the heapify and extraction operations take O(log n) time for each element.
- **Best-case**: Θ(n log n), as the heap still needs to be constructed and elements extracted.
- **Average-case**: Θ(n log n), as heap sort behaves similarly in most scenarios.

### Space Complexity:
- **Shell Sort**: O(1) because it sorts in-place without requiring extra memory.
- **Heap Sort**: O(1), as it also sorts in-place using a binary heap.

## Empirical Results

### Performance Measurements:
Both algorithms were tested with random, sorted, and reverse-sorted arrays of varying sizes (100, 1000, 10000, 100000 elements). The performance of **Shell Sort** shows improvement with Sedgewick’s gap sequence, while **Heap Sort** consistently demonstrates O(n log n) performance across different input sizes.

Performance graphs and detailed analysis can be found in the `docs/performance-plots/` directory.

## Code Review and Optimization

### Shell Sort:
- **Inefficiency**: Shell Sort uses a fixed gap sequence. We suggest exploring different sequences such as Knuth’s or Hibbard’s to optimize performance for specific input data.
- **Optimization**: Experimenting with various gap sequences could lead to better runtime on certain data sets.

### Heap Sort:
- **Inefficiency**: The use of recursion for heapify creates overhead, especially for large arrays.
- **Optimization**: Replacing recursion with an iterative approach would reduce stack overhead and improve performance for large datasets.

## How to Run

To compile and run the project:

1. Clone the repository:
   ```bash
 https://github.com/aiabagdat/assignment2-shellsort.git

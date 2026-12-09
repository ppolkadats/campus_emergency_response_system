# Time and Space Complexity Report

**Project:** Campus Emergency Response and Resource Dispatch System  
**Subject:** Data Structures and Algorithms  
**Member:** Paul Mcartney Gabison

## Introduction

For my part in our project, I used different data structures and algorithms to manage emergency incidents. This report explains their time and space complexity using Big-O notation.

Big-O notation helps us understand how the performance of an algorithm changes when the amount of data increases.

## Algorithms and Data Structures

| Algorithm / Structure | Operation | Time Complexity | Auxiliary Space |
|---|---|---|---|
| Custom Stack | Push and Pop | O(1) amortized for push, O(1) for pop | O(1) per operation, excluding array growth |
| Custom Linked List | Add event at the end | O(1) | O(1) per insertion |
| Sequential Search | Search incident by ID | O(n) worst case | O(1) |
| Bubble Sort | Sort incidents by severity | O(n²) worst case | O(1) |
| Selection Sort | Sort incidents by severity | O(n²) | O(1) |

## 1. Custom Stack

I used a custom Stack to store the history of actions made in the system.

The Stack follows the Last In, First Out (LIFO) principle. This means the newest action is the first one removed.

Push and Pop usually take O(1) time. Since my Stack uses a dynamic array, Push may sometimes take O(n) when the array needs to grow.

## 2. Custom Linked List

I used a custom Linked List to store the timeline of each incident.

Each event is connected to the next event using nodes.

Adding a new event takes O(1) time because the list keeps a reference to its last node.

## 3. Sequential Search

I used Sequential Search to find incidents by their ID.

The algorithm checks incidents one by one until the matching ID is found.

- Best case: O(1), when the incident is first.
- Worst case: O(n), when the incident is last or missing.
- Auxiliary space: O(1).

## 4. Bubble Sort

I used Bubble Sort to arrange incidents according to severity.

It compares two neighboring incidents and swaps them when they are in the wrong order.

- Best case: O(n), when the list is already sorted and the algorithm uses an early-stop check.
- Worst case: O(n²).
- Auxiliary space: O(1).

## 5. Selection Sort

I used Selection Sort to arrange incidents according to severity.

It searches for the incident with the lowest severity number and places it in the correct position.

- Best case: O(n²).
- Worst case: O(n²).
- Auxiliary space: O(1).

## Conclusion

I learned that different algorithms can give the same result but perform their operations differently. For example, Bubble Sort and Selection Sort both arrange incidents by severity, but they use different steps.

These algorithms helped me understand how data structures and algorithms can be used in an emergency response system.

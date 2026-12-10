# Time and Space Complexity Report

**Project:** Campus Emergency Response and Resource Dispatch System  
**Subject:** Data Structures and Algorithms  
**Member:** Paul Mcartney Gabison

## 1. Introduction

For my part in our project, I implemented different data structures and algorithms to help manage emergency incidents on campus.

This report explains their time and space complexities using **Big-O notation**.

Big-O notation helps us understand how an algorithm's performance changes when the amount of data increases.

## 2. Time and Space Complexity Summary

| Algorithm / Structure | Operation | Time Complexity | Auxiliary Space |
|---|---|---|---|
| Custom Stack | Push | O(1) amortized; O(n) worst case during resizing | O(1) normally; O(n) during resizing |
| Custom Stack | Pop | O(1) | O(1) |
| Custom Linked List | Add event at the end | O(1) with a tail reference | O(1) per insertion |
| Custom Linked List | Display timeline | O(n) | O(1) |
| Sequential Search | Search incident by ID | O(1) best; O(n) average/worst | O(1) |
| Bubble Sort | Sort incidents by severity | O(n) best with early stop; O(n²) average/worst | O(1) |
| Selection Sort | Sort incidents by severity | O(n²) best/average/worst | O(1) |

**Note:** Here, `n` represents the number of incidents, actions, or timeline events being processed. Auxiliary space means extra memory used by an operation, not the total memory used to store all records.

## 3. Custom Stack

I used a custom Stack to store the history of actions performed in the system.

The Stack follows the **Last In, First Out (LIFO)** principle. This means the newest action is the first one removed.

**Time Complexity:**

- Push: O(1) amortized
- Pop: O(1)
- Worst-case Push: O(n) if the internal array needs resizing

**Space Complexity:** The entire Stack requires O(n) storage for n actions. A normal Push or Pop operation requires O(1) auxiliary space, but resizing may temporarily require O(n) extra memory.

**Simple Explanation:**

The Stack works like a pile of plates. When we add a new plate, we put it on top. When we remove a plate, we take the top one first.

In our project, the newest action is added to the Stack.

## 4. Custom Linked List

I used a custom Linked List to store the timeline of each reported incident.

Each event is stored inside a node connected to the next node.

**Time Complexity:**

- Adding an event: O(1), when the list maintains a reference to its last node
- Displaying all events: O(n)

**Space Complexity:** Each new event requires O(1) additional storage. Storing n timeline events requires O(n) total memory.

**Simple Explanation:**

A Linked List is like a chain. Every part connects to the next part.

In our system, the timeline records events such as when an incident was reported, dispatched, and resolved.

## 5. Sequential Search

I used Sequential Search to find incidents using their IDs.

The algorithm checks each incident one by one until it finds the matching ID.

**Time Complexity:**

- Best case: O(1)
- Average case: O(n)
- Worst case: O(n)

**Auxiliary Space:** O(1)

**Simple Explanation:**

Imagine looking for a student's name on an attendance sheet. You check each name until you find the person you're looking for.

Our program does the same thing when searching for an incident ID.

## 6. Bubble Sort

I used Bubble Sort to arrange incidents according to their severity levels.

Bubble Sort compares neighboring incidents and swaps them if they are in the wrong order.

**Time Complexity:**

- Best case: O(n), if the implementation uses an early-stop check
- Average case: O(n²)
- Worst case: O(n²)

**Auxiliary Space:** O(1)

**Simple Explanation:**

Bubble Sort compares two neighboring items repeatedly until the items are arranged correctly.

In our project, incidents with lower severity numbers have higher priority. For example, severity 1 represents a Critical emergency.

**Note:** If the implementation does not use an early-stop check, its best-case time complexity may also be O(n²).

## 7. Selection Sort

I used Selection Sort to arrange incidents according to severity.

Selection Sort searches the remaining unsorted items for the lowest severity number and places that incident in its correct position.

**Time Complexity:**

- Best case: O(n²)
- Average case: O(n²)
- Worst case: O(n²)

**Auxiliary Space:** O(1)

**Simple Explanation:**

Imagine arranging students by height. You look for the shortest remaining student and place them in the next correct position.

Selection Sort follows a similar process, but our system uses incident severity instead of height.

## 8. Comparison of Bubble Sort and Selection Sort

Both Bubble Sort and Selection Sort can arrange incidents by severity.

However, they use different approaches.

**Bubble Sort** compares neighboring incidents and swaps them repeatedly.

**Selection Sort** finds the lowest severity number in the remaining unsorted portion and places it in the next correct position.

Both algorithms have O(n²) average and worst-case time complexity.

## 9. Conclusion

Through this project, I learned that different algorithms can produce the same result but perform their operations differently.

The Custom Stack and Linked List helped us organize action history and incident timelines. Sequential Search helped us find incidents, while Bubble Sort and Selection Sort helped us arrange incidents according to severity.

This project helped me understand how Data Structures and Algorithms can be applied to a campus emergency response system.

# Campus Emergency Response and Resource Dispatch System

## Project Overview

The Campus Emergency Response and Resource Dispatch System is a Java-based application designed to help manage emergency incidents within a university campus.

This system records reported incidents, prioritizes emergency cases, manages responders and resources, and recommends routes between campus locations.

We developed this project to demonstrate how different Data Structures and Algorithms (DSA) can be used in a campus emergency response system.

## Main Features

- Incident recording and management
- Emergency priority management
- Responder dispatching and incident resolution
- Resource tracking
- Campus navigation using Graphs
- Breadth-First Search (BFS) and Depth-First Search (DFS)
- Emergency route recommendations
- Incident history and action management
- Sorting and searching algorithms

## Data Structures and Algorithms Used

### Data Structures

- **Queue** – Stores newly reported incidents in First In, First Out (FIFO) order.
- **Priority Heap** – Prioritizes incidents based on their emergency severity.
- **Binary Search Tree (BST)** – Stores and searches incidents using their IDs.
- **Stack** – Records the actions performed in the system.
- **Linked List** – Stores the timeline or history of an incident.
- **Graph** – Represents campus locations and their connecting roads.
- **PriorityQueue** – Used by the route recommendation algorithm.

### Sorting Algorithms

- Bubble Sort
- Selection Sort
- Insertion Sort
- Merge Sort
- Quick Sort

### Searching Algorithms

- Sequential Search
- Iterative Binary Search
- Recursive Binary Search
- Breadth-First Search (BFS)
- Depth-First Search (DFS)

## Main Menu Features

Our system uses a console-based menu where users can select the following options:

| Option | Feature |
|---|---|
| 1 | Report Incident |
| 2 | View Incidents |
| 3 | View Responders |
| 4 | View Resources |
| 5 | View Action History |
| 6 | Search Incident by ID |
| 7 | Sort Incidents using Bubble Sort |
| 8 | Sort Incidents using Selection Sort |
| 9 | View Incoming Queue |
| 10 | Prioritize Incoming Incidents |
| 11 | Dispatch Responder |
| 12 | Resolve Incident |
| 13 | View Campus Map and Locations |
| 14 | BFS Route |
| 15 | DFS Traversal |
| 16 | Recommend Emergency Route |
| 0 | Exit |

Additional sorting and searching algorithms can also be demonstrated through their separate Java classes and tests.

## Technologies

- Java
- JDK 11 or later
- Visual Studio Code
- Git
- GitHub

## Team Members and Contributions

### Paul Mcartney Gabison

- Developed the main Console Menu.
- Created the Incident, Responder, and Resource models.
- Implemented the custom Stack and Linked List.
- Implemented Bubble Sort, Selection Sort, and Sequential Search.
- Created tests for assigned features.
- Integrated the team's features into the Console Menu.

### Charles Sven Obida

- Implemented the custom Queue, Priority Heap, and Binary Search Tree.
- Developed incident reporting, prioritization, dispatching, and resolution logic.
- Implemented Insertion Sort and Iterative Binary Search.
- Created tests for assigned features.

### Athena Mae Aranas

- Developed the Campus Graph and its locations.
- Implemented Breadth-First Search and Depth-First Search.
- Implemented the emergency route recommendation features.
- Implemented Merge Sort, Quick Sort, and Recursive Binary Search.
- Worked on sorting benchmarks, diagrams, and related documentation.

## How to Run the Program

To run our project, make sure Java JDK 11 or later is installed on your computer. We used Visual Studio Code to develop and test our Java program.

### Steps

1. Download or clone our GitHub repository.
2. Open the project folder in Visual Studio Code.
3. Open the terminal in VS Code.
4. Compile the Java files using this command:

   `javac -d manual-build src/campus/*.java`

5. After compiling, run the program:

   `java -cp manual-build campus.Main`

6. The main menu will appear. Enter the number of the option you want to use.

## How to Run the Tests

We created test classes to check the normal, boundary, and invalid cases of our algorithms and data structures.

First, compile the source and test files:

`javac -d manual-build src/campus/*.java test/campus/tests/*.java`

Example: Run the Incident Manager tests:

`java -cp manual-build campus.tests.IncidentManagerTest`

Example: Run the Sorting and Searching tests:

`java -cp manual-build campus.tests.SortAndSearchTest`

The tests display which checks passed or failed.

## Example Emergency Scenario

1. Report an incident with ID 1001 and severity 4 (Low).
2. Report another incident with ID 1002 and severity 1 (Critical).
3. View the Incoming Queue to see the incidents in reporting order.
4. Prioritize the incidents using the Priority Heap.
5. Dispatch an available responder to the most urgent incident.
6. Resolve the incident after the emergency has been handled.
7. View the incident status, timeline, and action history.

This scenario demonstrates how our Queue, Heap, BST, Stack, and Linked List work together.

## Campus Navigation Example

Our campus graph contains five locations:

- Library
- Canteen
- Computer Laboratory
- Gymnasium
- Administration Building

The system can display the campus roads, perform BFS and DFS traversals, and recommend routes based on road distance.

For example, the route from Library to Gymnasium through the Administration Building has a total road weight of 420.

## Notes

- Make sure Java is installed properly.
- Run the commands inside the main project folder.
- Save your Java files before compiling.
- Our system runs through the terminal.
- Incident records are currently stored in memory and will reset when the program closes.
- Severity 1 is the highest priority, while severity 4 is the lowest.
- BFS finds routes with the fewest roads, while the route recommender considers road distance.

## Project Status

Currently under development as a final project. The team's main features have been integrated and tested on the integration branch, with the Pull Request awaiting review.

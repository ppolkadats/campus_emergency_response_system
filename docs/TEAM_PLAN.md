# Team 01 — Work Plan

## Project
Campus Emergency Response and Resource Dispatch System

## Members
- Paul Mcartney Gabison
- Charles Sven Obida
- Athena Mae Aranas

## File Organization
- src/campus/ — Application code
- test/campus/tests/ — Tests
- docs/ — Plans, diagrams, reports, and contribution logs
- data/ — Fictional sample data and demonstration scenarios

Each Java class has its own file.
Application classes use package campus.
Test classes use package campus.tests.

## Paul Mcartney Gabison
Branch: feature/paul-gabison

Assigned work:
- Main program and console menu
- Input validation
- Incident, responder, and resource model classes
- Responder and resource operations
- Custom stack for action history
- Custom linked list for incident timelines
- Bubble Sort and Selection Sort
- Sequential Search
- Tests for these features
- README setup and run instructions

## Charles Sven Obida
Branch: feature/sven-obida

Assigned work:
- Custom FIFO queue for incoming incidents
- Custom priority heap for waiting incidents
- Custom binary search tree for incident IDs
- Incident reporting and prioritization
- Responder dispatch and incident resolution
- Insertion Sort
- Iterative Binary Search
- Tests for these features
- Incident workflow documentation

## Athena Mae Aranas
Branch: feature/athena-aranas

Assigned work:
- Campus locations, roads, and graph
- Breadth-First Search
- Depth-First Search
- Greedy route recommendation
- Java PriorityQueue with a Comparator for routing
- Merge Sort and Quick Sort
- Recursive Binary Search
- Shared benchmark runner
- Tests for these features
- Diagram and benchmark report assembly

## Shared Responsibilities
- Agree on model fields and method names before integration.
- Implement our assigned structures and algorithms.
- Test normal, boundary, and invalid-operation cases.
- Explain the time and auxiliary-space complexity of our work.
- Contribute actual benchmark results at three input sizes.
- Compare sorting algorithms using identical input copies.
- Use binary search only on data sorted by the search key.
- Maintain individual contribution logs.
- Participate in the final demonstration.

## GitHub Workflow
1. Create an Issue for a task and assign its owner.
2. Work on our own feature branch.
3. Complete and check a focused piece of work.
4. Commit with a clear message.
5. Open a pull request into main.
6. Ask another member to review it before merging.
7. Update our branches with the shared changes.

Each member must make at least five meaningful commits
and open at least one reviewed pull request.

## Commit Message Format
- chore: project setup
- feat: a new feature
- fix: a bug correction
- test: added or improved tests
- docs: documentation

Examples:
- feat: add incident reporting form
- fix: reject duplicate incident IDs
- test: cover empty queue operations
- docs: explain how to run the application

## Review Rotation
- Paul's work: Athena reviews.
- Charles's work: Paul reviews.
- Athena's work: Charles reviews.

## First Coding Tasks
- Paul: create the initial menu and Incident model.
- Charles: implement and test the custom FIFO queue.
- Athena: create the campus graph and sample connections.

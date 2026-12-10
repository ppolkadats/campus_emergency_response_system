Incident Workflow and Big-O Notes

Member: Charles Sven Obida

How an Incident Goes Through the System
1. New Report (`IncidentQueue`): New emergency reports go into the FIFO queue first so they are received in the order they arrive.
2. Save by ID (`IncidentBST`): Each incident is added to the Binary Search Tree using its ID. If the ID already exists, it gets blocked so there are no duplicates.
3. Prioritize (`IncidentHeap`): Waiting incidents go into the priority heap so the most urgent emergency (Severity 1) is always on top. If two incidents have the same severity, the smaller ID goes first.
4. Dispatch and Resolve: The top incident is taken from the heap and given to an available responder. Its status changes from `REPORTED` to `DISPATCHED`, then to `RESOLVED` when done, and the responder becomes available again.
5. Sort and Search (`InsertionSort` and `IterativeBinarySearch`): `InsertionSort` sorts a copy of the incident list by ID without changing the original list. Once sorted, `IterativeBinarySearch` finds any incident by ID.

Time and Auxiliary Space Complexity (Big-O)
- IncidentQueue (`enqueue`, `dequeue`, `peek`): Time: O(1) | Auxiliary Space: O(1). It keeps direct pointers to the front and back of the line, so adding or removing is instant.
- IncidentHeap (`insert`, `extractMax`): Time: O(log n) | Auxiliary Space: O(1). Moving an item up or down only goes along the height of the heap. `peek` is O(1) time and O(1) space.
- IncidentBST (`insert`, `search`, `delete`): Time: O(log n) average, O(n) worst case (if IDs are added in sorted order) | Auxiliary Space: O(1) for `insert` and `search` (uses loops), O(h) for `delete` (uses recursion based on tree height).
- InsertionSort (`sortById`): Time: O(n) best case (already sorted), O(n²) worst case | Auxiliary Space: O(1) for the sorting itself, plus O(n) for the copied array.
- IterativeBinarySearch (`searchById`): Time: O(log n) worst case | Auxiliary Space: O(1). Each loop cuts the sorted array in half and does not use recursion.
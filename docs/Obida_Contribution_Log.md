Contribution Log - Charles Sven Obida

Branch: feature/sven-obida 
Pull Request: PR #___ (Reviewer: Paul Mcartney Gabison)

Modules Completed
- `src/campus/IncidentQueue.java` - Custom FIFO queue for incoming incidents
- `src/campus/IncidentHeap.java` - Custom priority heap (Severity 1 goes first; smaller ID breaks ties)
- `src/campus/IncidentBST.java` - Custom Binary Search Tree to store incidents by ID and block duplicates
- `src/campus/InsertionSort.java` - Insertion Sort that sorts a copy of the incident array by ID
- `src/campus/IterativeBinarySearch.java` - Iterative Binary Search to find an incident ID in a sorted array
- `docs/INCIDENT_WORKFLOW.md` - Incident workflow guide and Big-O notes for my code

Tests Written
All test files check normal cases, edge cases (empty or 1 item), and invalid inputs (null values, duplicate IDs, missing IDs):
- `test/campus/tests/IncidentQueueTest.java` - 14 passed, 0 failed
- `test/campus/tests/IncidentHeapTest.java` - 15 passed, 0 failed
- `test/campus/tests/IncidentBSTTest.java` - 15 passed, 0 failed
- `test/campus/tests/SortAndSearchTest.java` - 15 passed, 0 failed

Commits
- `feat: add incoming incidents queue`
- `test: add tests for incoming incidents queue`
- `feat: implement custom max-heap IncidentHeap for priority dispatch`
- `test: fix IncidentHeapTest cases`
- `feat: add binary search tree for incident IDs`
- `test: add normal, boundary, and invalid tests for IncidentBST`
- `feat: add Insertion Sort and Iterative Binary Search`
- `test: add tests for Insertion Sort and Iterative Binary Search`
- `fix: prioritize severity 1 in IncidentHeap and use severity 1-4 in tests`
- `docs: add contribution log and incident workflow`

Bugs Fixed
- Changed `>` to `<` in `IncidentHeap.java` so Severity 1 (Critical) is handled first instead of higher numbers.
- Changed severity 5 to severity 1 in my test files so all tests follow our team's 1 to 4 severity scale.
- Fixed `IncidentHeapTest.java` after pasting the wrong class code into it by mistake.
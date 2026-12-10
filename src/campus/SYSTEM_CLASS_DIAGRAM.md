classDiagram

    class CampusLocation {

        -String name

        +getName()

        +toString()

        +equals()

        +hashCode()

    }

    class Edge {

        -CampusLocation destination

        -int distance

        +getDestination()

        +getDistance()

    }

    class CampusGraph {

        -Map adjacencyList

        +addLocation()

        +addRoad()

        +getNeighbors()

        +getLocations()

        +containsLocation()

        +displayGraph()

    }

    class BreadthFirstSearch {

        +findShortestRoute()

    }

    class DepthFirstSearch {

        +findReachableLocations()

    }

    class RouteRecommender {

        +recommendRoute()

    }

    class MergeSort {

        +sort()

    }

    class QuickSort {

        +sort()

    }

    class RecursiveBinarySearch {

        +search()

    }

    class SortingBenchmark {

        +main()

        -generateData()

        -benchmarkMerge()

        -benchmarkQuick()

        -isSorted()

    }

    CampusGraph --> CampusLocation

    CampusGraph --> Edge

    Edge --> CampusLocation

    BreadthFirstSearch --> CampusGraph

    DepthFirstSearch --> CampusGraph

    RouteRecommender --> CampusGraph

    SortingBenchmark --> MergeSort

    SortingBenchmark --> QuickSort
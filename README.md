# Topological Sort

The code for the chapter on topological sort: Kahn's algorithm, its backward version, and the depth-first version. Each one returns the vertices of a directed graph in a topological order. Every version assumes the graph has no cycle, and none of them checks for one. The three versions share one JUnit suite, and so does the hash set they use.

## Prerequisites

- JDK 17+ (JUnit 6 requires it).
- The JUnit jar is already vendored in `lib/`; there is nothing to download.

## Repository layout

```plaintext
code/
  README.md
  .gitignore
  lib/
    junit-platform-console-standalone-6.1.0.jar
  src/
    main/
      topologicalsort/
        TopologicalSortKahn.java          # Kahn's algorithm
        TopologicalSortKahnBackward.java  # Kahn's algorithm backward
        TopologicalSortDepthFirst.java    # the depth-first version
      graph/
        Graph.java                        # unchanged copy of the Graph ADT
        AdjacencyListGraph.java           # unchanged copy of the implementation from the chapter on graphs
      queue/
        Queue.java                        # unchanged copy of the course Queue ADT
        LinkedQueue.java                  # unchanged copy of the course linked queue
      list/
        List.java                         # unchanged copy of the course List ADT
        ArrayList.java                    # unchanged copy of the course array list
      set/
        Set.java                          # unchanged copy of the course Set ADT
        HashSet.java                      # a hash set with separate chaining, copied from the chapter on separate chaining
      map/
        Map.java                          # unchanged copy of the course Map ADT
        HashMap.java                      # unchanged copy of the course hash table
      demo/
        TopologicalSortKahnDemo.java
        TopologicalSortKahnBackwardDemo.java
        TopologicalSortDepthFirstDemo.java
    test/
      topologicalsort/
        TopologicalSortTest.java              # the scenarios, written once
        TopologicalSortKahnTest.java          # runs them against Kahn's algorithm
        TopologicalSortKahnBackwardTest.java  # runs them against the backward version
        TopologicalSortDepthFirstTest.java    # runs them against the depth-first version
      set/
        SetTest.java                      # unchanged copy of the course Set contract suite
        HashSetTest.java                  # runs it against HashSet
  scripts/
    test.sh                               # compile and run the JUnit tests
    run.sh                                # compile and run one demo
```

## How to compile and run

- `scripts/test.sh` — compiles everything and runs the full JUnit suite.
- `scripts/test.sh topologicalsort.TopologicalSortKahnTest` — compiles everything and runs only that test class.
- `scripts/run.sh demo.TopologicalSortKahnDemo` — compiles everything and runs that one demo. Every class you implement has its own demo.

## Contents

- `topologicalsort.TopologicalSortKahn` — `topologicalOrder` keeps the in-degree of each vertex in a `HashMap` and the ready vertices in a `LinkedQueue`. It takes a ready vertex, adds it to the order, and lowers the in-degree of each of its out-neighbors.
- `topologicalsort.TopologicalSortKahnBackward` — `topologicalOrder` keeps the out-degree of each vertex and collects the in-neighbors of every vertex before the loop. It builds the reverse order, then reads it backward.
- `topologicalsort.TopologicalSortDepthFirst` — `topologicalOrder` starts a recursive depth-first search from every vertex that is not visited yet. It adds a vertex to the reverse order when its call returns, then reads the reverse order backward.
- `topologicalsort.TopologicalSortTest` — the scenarios every version must pass. A graph can have more than one topological order, so most tests check that every edge points forward, or check the place of a vertex that has only one possible place.
- `set.HashSet` — the visited set and the sets of in-neighbors: the hash set from the chapter on separate chaining, copied unchanged. `set.HashSetTest` is copied with it: it runs the course `Set` contract suite against `HashSet`, then checks the buckets by reflection.
- `demo.TopologicalSortKahnDemo`, `demo.TopologicalSortKahnBackwardDemo`, and `demo.TopologicalSortDepthFirstDemo` — each runs one version on the chapter's graph of six courses and prints the order.

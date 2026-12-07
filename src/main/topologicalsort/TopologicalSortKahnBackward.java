package topologicalsort;

import graph.Graph;
import list.ArrayList;
import list.List;
import map.HashMap;
import map.Map;
import queue.LinkedQueue;
import queue.Queue;
import set.HashSet;
import set.Set;

/** Kahn's algorithm backward: a topological order built from the back. */
public final class TopologicalSortKahnBackward {

  private TopologicalSortKahnBackward() {
    // This class should not be instantiated!
  }

  // Returns the vertices of graph in a topological order.
  // Assumes graph is not null and has no cycle.
  public static <V> List<V> topologicalOrder(Graph<V> graph) {
    Map<V, Integer> outDegree = new HashMap<>();
    Map<V, Set<V>> inNeighbors = new HashMap<>();
    for (V vertex : graph.vertices()) {
      outDegree.put(vertex, 0);
      inNeighbors.put(vertex, new HashSet<>());
    }
    for (V vertex : graph.vertices()) {
      for (V neighbor : graph.neighbors(vertex)) {
        outDegree.put(vertex, outDegree.get(vertex) + 1);
        inNeighbors.get(neighbor).add(vertex);
      }
    }

    Queue<V> ready = new LinkedQueue<>();
    for (V vertex : graph.vertices()) {
      if (outDegree.get(vertex) == 0) {
        ready.enqueue(vertex);
      }
    }

    List<V> reverseOrder = new ArrayList<>();
    while (!ready.isEmpty()) {
      V vertex = ready.front();
      ready.dequeue();
      reverseOrder.add(vertex);
      for (V inNeighbor : inNeighbors.get(vertex)) {
        outDegree.put(inNeighbor, outDegree.get(inNeighbor) - 1);
        if (outDegree.get(inNeighbor) == 0) {
          ready.enqueue(inNeighbor);
        }
      }
    }

    List<V> order = new ArrayList<>();
    for (int i = reverseOrder.size() - 1; i >= 0; i--) {
      order.add(reverseOrder.get(i));
    }
    return order;
  }
}

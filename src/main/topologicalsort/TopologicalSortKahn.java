package topologicalsort;

import graph.Graph;
import list.ArrayList;
import list.List;
import map.HashMap;
import map.Map;
import queue.LinkedQueue;
import queue.Queue;

/** Kahn's algorithm: a topological order built from the front. */
public final class TopologicalSortKahn {

  private TopologicalSortKahn() {
    // This class should not be instantiated!
  }

  // Returns the vertices of graph in a topological order.
  // Assumes graph is not null and has no cycle.
  public static <V> List<V> topologicalOrder(Graph<V> graph) {
    Map<V, Integer> inDegree = new HashMap<>();
    for (V vertex : graph.vertices()) {
      inDegree.put(vertex, 0);
    }
    for (V vertex : graph.vertices()) {
      for (V neighbor : graph.neighbors(vertex)) {
        inDegree.put(neighbor, inDegree.get(neighbor) + 1);
      }
    }

    Queue<V> ready = new LinkedQueue<>();
    for (V vertex : graph.vertices()) {
      if (inDegree.get(vertex) == 0) {
        ready.enqueue(vertex);
      }
    }

    List<V> order = new ArrayList<>();
    while (!ready.isEmpty()) {
      V vertex = ready.front();
      ready.dequeue();
      order.add(vertex);
      for (V neighbor : graph.neighbors(vertex)) {
        inDegree.put(neighbor, inDegree.get(neighbor) - 1);
        if (inDegree.get(neighbor) == 0) {
          ready.enqueue(neighbor);
        }
      }
    }
    return order;
  }
}

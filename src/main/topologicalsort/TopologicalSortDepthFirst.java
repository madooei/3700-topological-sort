package topologicalsort;

import graph.Graph;
import list.ArrayList;
import list.List;
import set.HashSet;
import set.Set;

/** The depth-first version: a topological order built from the back by a depth-first search. */
public final class TopologicalSortDepthFirst {

  private TopologicalSortDepthFirst() {
    // This class should not be instantiated!
  }

  // Returns the vertices of graph in a topological order.
  // Assumes graph is not null and has no cycle.
  public static <V> List<V> topologicalOrder(Graph<V> graph) {
    Set<V> visited = new HashSet<>();
    List<V> reverseOrder = new ArrayList<>();
    for (V vertex : graph.vertices()) {
      if (!visited.contains(vertex)) {
        search(graph, vertex, visited, reverseOrder);
      }
    }
    return reversed(reverseOrder);
  }

  // Marks vertex as visited, searches from each neighbor not yet visited,
  // then adds vertex to the reverse order.
  private static <V> void search(Graph<V> graph, V vertex, Set<V> visited, List<V> reverseOrder) {
    visited.add(vertex);
    for (V neighbor : graph.neighbors(vertex)) {
      if (!visited.contains(neighbor)) {
        search(graph, neighbor, visited, reverseOrder);
      }
    }
    reverseOrder.add(vertex);
  }

  // Returns a new list with the elements of list from the last to the first.
  private static <V> List<V> reversed(List<V> list) {
    List<V> result = new ArrayList<>();
    for (int i = list.size() - 1; i >= 0; i--) {
      result.add(list.get(i));
    }
    return result;
  }
}

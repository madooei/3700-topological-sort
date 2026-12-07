package topologicalsort;

import graph.Graph;
import list.List;
import set.Set;

/** The depth-first version: a topological order built from the back by a depth-first search. */
public final class TopologicalSortDepthFirst {

  private TopologicalSortDepthFirst() {
    // This class should not be instantiated!
  }

  // Returns the vertices of graph in a topological order.
  // Assumes graph is not null and has no cycle.
  public static <V> List<V> topologicalOrder(Graph<V> graph) {
    // TODO: Implement me
    throw new UnsupportedOperationException("TODO: Implement me");
  }

  // Marks vertex as visited, searches from each neighbor not yet visited,
  // then adds vertex to the reverse order.
  private static <V> void search(Graph<V> graph, V vertex, Set<V> visited, List<V> reverseOrder) {
    // TODO: Implement me
    throw new UnsupportedOperationException("TODO: Implement me");
  }

  // Returns a new list with the elements of list from the last to the first.
  private static <V> List<V> reversed(List<V> list) {
    // TODO: Implement me
    throw new UnsupportedOperationException("TODO: Implement me");
  }
}

package demo;

import graph.AdjacencyListGraph;
import graph.Graph;
import list.List;
import topologicalsort.TopologicalSortKahnBackward;

/** A demo of TopologicalSortKahnBackward on the chapter's graph of six classes. */
public final class TopologicalSortKahnBackwardDemo {

  private TopologicalSortKahnBackwardDemo() {
    // This class should not be instantiated!
  }

  public static void main(String[] args) {
    Graph<Integer> graph = buildClassGraph();
    System.out.println("edges: 0->1, 0->2, 1->3, 1->4, 2->3, 3->5, 5->4");

    // The graph has two topological orders. Expect 0, 1, 2, 3, 5, 4 or 0, 2, 1, 3, 5, 4.
    List<Integer> order = TopologicalSortKahnBackward.topologicalOrder(graph);
    String line = "order:";
    for (int i = 0; i < order.size(); i++) {
      line += " " + order.get(i);
    }
    System.out.println(line);
  }

  // The chapter's example: six classes, 0 through 5. An edge goes from a
  // class to a class that uses it.
  private static Graph<Integer> buildClassGraph() {
    Graph<Integer> graph = new AdjacencyListGraph<>();
    for (int vertex = 0; vertex <= 5; vertex++) {
      graph.addVertex(vertex);
    }
    graph.addEdge(0, 1);
    graph.addEdge(0, 2);
    graph.addEdge(1, 3);
    graph.addEdge(1, 4);
    graph.addEdge(2, 3);
    graph.addEdge(3, 5);
    graph.addEdge(5, 4);
    return graph;
  }
}

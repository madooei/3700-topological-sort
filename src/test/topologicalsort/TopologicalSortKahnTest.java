package topologicalsort;

import graph.Graph;
import list.List;

/** Runs the topological sort scenarios against Kahn's algorithm. */
public class TopologicalSortKahnTest extends TopologicalSortTest {

  @Override
  protected List<Integer> topologicalOrder(Graph<Integer> graph) {
    return TopologicalSortKahn.topologicalOrder(graph);
  }
}

package topologicalsort;

import graph.Graph;
import list.List;

/** Runs the topological sort scenarios against the depth-first version. */
public class TopologicalSortDepthFirstTest extends TopologicalSortTest {

  @Override
  protected List<Integer> topologicalOrder(Graph<Integer> graph) {
    return TopologicalSortDepthFirst.topologicalOrder(graph);
  }
}

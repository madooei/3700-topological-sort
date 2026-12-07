package topologicalsort;

import graph.Graph;
import list.List;

/** Runs the topological sort scenarios against the backward version of Kahn's algorithm. */
public class TopologicalSortKahnBackwardTest extends TopologicalSortTest {

  @Override
  protected List<Integer> topologicalOrder(Graph<Integer> graph) {
    return TopologicalSortKahnBackward.topologicalOrder(graph);
  }
}

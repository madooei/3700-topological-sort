package topologicalsort;

import graph.AdjacencyListGraph;
import graph.Graph;
import list.List;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The scenarios for a method that returns the vertices of a graph with no
 * cycle in a topological order. A concrete subclass supplies
 * topologicalOrder() to pick the version under test.
 */
public abstract class TopologicalSortTest {

  // Calls the version of topologicalOrder under test.
  protected abstract List<Integer> topologicalOrder(Graph<Integer> graph);

  @Test
  public void orderOfAnEmptyGraphIsEmpty() {
    List<Integer> order = topologicalOrder(vertices(0));
    assertEquals(0, order.size());
  }

  @Test
  public void orderOfALoneVertexHasOneVertex() {
    List<Integer> order = topologicalOrder(vertices(1));
    assertEquals(1, order.size());
  }

  @Test
  public void orderOfALoneVertexIsThatVertex() {
    List<Integer> order = topologicalOrder(vertices(1));
    assertEquals(0, order.indexOf(0));
  }

  @Test
  public void orderOfOneEdgePutsTheStartFirst() {
    Graph<Integer> graph = vertices(2);
    graph.addEdge(0, 1);
    List<Integer> order = topologicalOrder(graph);
    assertEquals(0, order.indexOf(0));
  }

  @Test
  public void orderFollowsAnEdgeFromALargerToASmallerVertex() {
    Graph<Integer> graph = vertices(2);
    graph.addEdge(1, 0);
    List<Integer> order = topologicalOrder(graph);
    assertEquals(0, order.indexOf(1));
  }

  @Test
  public void orderOfVerticesWithNoEdgesHasEveryVertex() {
    List<Integer> order = topologicalOrder(vertices(4));
    assertEquals(4, order.size());
  }

  @Test
  public void orderOfAChainIsTheChain() {
    // 3 -> 2 -> 1 -> 0 has one topological order: 3, 2, 1, 0.
    Graph<Integer> graph = vertices(4);
    graph.addEdge(3, 2);
    graph.addEdge(2, 1);
    graph.addEdge(1, 0);
    List<Integer> order = topologicalOrder(graph);
    assertEquals(0, order.indexOf(3));
    assertEquals(1, order.indexOf(2));
    assertEquals(2, order.indexOf(1));
    assertEquals(3, order.indexOf(0));
  }

  @Test
  public void orderOfTheCourseGraphHasSixVertices() {
    List<Integer> order = topologicalOrder(courseGraph());
    assertEquals(6, order.size());
  }

  @Test
  public void orderOfTheCourseGraphHasEveryVertex() {
    List<Integer> order = topologicalOrder(courseGraph());
    for (int vertex = 0; vertex <= 5; vertex++) {
      assertTrue(order.contains(vertex));
    }
  }

  @Test
  public void orderPutsTheCourseWithNoPrerequisitesFirst() {
    List<Integer> order = topologicalOrder(courseGraph());
    assertEquals(0, order.indexOf(0));
  }

  @Test
  public void orderPutsThreeAfterBothOfItsPrerequisites() {
    // The course graph has two orders: 0, 1, 2, 3, 5, 4 and 0, 2, 1, 3, 5, 4.
    List<Integer> order = topologicalOrder(courseGraph());
    assertEquals(3, order.indexOf(3));
  }

  @Test
  public void orderPutsFiveBeforeFour() {
    // A breadth-first search from 0 reaches 4 before 5.
    List<Integer> order = topologicalOrder(courseGraph());
    assertEquals(4, order.indexOf(5));
  }

  @Test
  public void orderPutsTheLastCourseLast() {
    List<Integer> order = topologicalOrder(courseGraph());
    assertEquals(5, order.indexOf(4));
  }

  @Test
  public void everyEdgeOfTheCourseGraphPointsForward() {
    Graph<Integer> graph = courseGraph();
    List<Integer> order = topologicalOrder(graph);
    assertEveryEdgePointsForward(graph, order);
  }

  @Test
  public void orderOfTwoSeparateChainsHasEveryVertex() {
    // A search from one vertex does not reach the other chain.
    List<Integer> order = topologicalOrder(twoChains());
    assertEquals(4, order.size());
  }

  @Test
  public void orderOfTwoSeparateChainsKeepsEachChain() {
    Graph<Integer> graph = twoChains();
    List<Integer> order = topologicalOrder(graph);
    assertEveryEdgePointsForward(graph, order);
  }

  @Test
  public void orderPutsAVertexAfterEveryOneOfItsPrerequisites() {
    // 0, 1, and 2 each have an edge to 3, so 3 goes last.
    Graph<Integer> graph = vertices(4);
    graph.addEdge(0, 3);
    graph.addEdge(1, 3);
    graph.addEdge(2, 3);
    List<Integer> order = topologicalOrder(graph);
    assertEquals(3, order.indexOf(3));
  }

  @Test
  public void orderPutsAVertexBeforeEveryOneOfItsDependents() {
    // 3 has an edge to each of 0, 1, and 2, so 3 goes first.
    Graph<Integer> graph = vertices(4);
    graph.addEdge(3, 0);
    graph.addEdge(3, 1);
    graph.addEdge(3, 2);
    List<Integer> order = topologicalOrder(graph);
    assertEquals(0, order.indexOf(3));
  }

  @Test
  public void orderOfALargerGraphHasEveryVertex() {
    List<Integer> order = topologicalOrder(largerGraph());
    assertEquals(10, order.size());
  }

  @Test
  public void everyEdgeOfALargerGraphPointsForward() {
    Graph<Integer> graph = largerGraph();
    List<Integer> order = topologicalOrder(graph);
    assertEveryEdgePointsForward(graph, order);
  }

  @Test
  public void orderDoesNotChangeTheEdgesOfTheGraph() {
    Graph<Integer> graph = courseGraph();
    topologicalOrder(graph);
    assertEquals(7, graph.numEdges());
  }

  // Checks that for every edge, the vertex it leaves comes before the vertex it enters.
  private void assertEveryEdgePointsForward(Graph<Integer> graph, List<Integer> order) {
    for (Integer vertex : graph.vertices()) {
      for (Integer neighbor : graph.neighbors(vertex)) {
        assertTrue(order.indexOf(vertex) < order.indexOf(neighbor));
      }
    }
  }

  // Returns a graph with the vertices 0 to count - 1 and no edges.
  private Graph<Integer> vertices(int count) {
    Graph<Integer> graph = new AdjacencyListGraph<>();
    for (int vertex = 0; vertex < count; vertex++) {
      graph.addVertex(vertex);
    }
    return graph;
  }

  // The six courses: an edge goes from a prerequisite to the course that needs it.
  private Graph<Integer> courseGraph() {
    Graph<Integer> graph = vertices(6);
    graph.addEdge(0, 1);
    graph.addEdge(0, 2);
    graph.addEdge(1, 3);
    graph.addEdge(1, 4);
    graph.addEdge(2, 3);
    graph.addEdge(3, 5);
    graph.addEdge(5, 4);
    return graph;
  }

  // The chains 0 -> 1 and 2 -> 3, with no edge between them.
  private Graph<Integer> twoChains() {
    Graph<Integer> graph = vertices(4);
    graph.addEdge(0, 1);
    graph.addEdge(2, 3);
    return graph;
  }

  // Ten vertices and fourteen edges, with no cycle. Most edges go from a
  // larger to a smaller vertex, and 4 -> 9 goes the other way.
  private Graph<Integer> largerGraph() {
    Graph<Integer> graph = vertices(10);
    graph.addEdge(9, 7);
    graph.addEdge(9, 3);
    graph.addEdge(7, 5);
    graph.addEdge(3, 5);
    graph.addEdge(3, 1);
    graph.addEdge(5, 0);
    graph.addEdge(1, 0);
    graph.addEdge(8, 6);
    graph.addEdge(8, 3);
    graph.addEdge(6, 4);
    graph.addEdge(6, 1);
    graph.addEdge(4, 2);
    graph.addEdge(4, 9);
    graph.addEdge(2, 0);
    return graph;
  }
}

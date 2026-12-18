/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Tests for ConcreteEdgesGraph.
 *
 * This class runs the GraphInstanceTest tests against ConcreteEdgesGraph, as
 * well as tests for that particular implementation.
 *
 * Tests against the Graph spec should be in GraphInstanceTest.
 */
public class ConcreteEdgesGraphTest extends GraphInstanceTest {

    /*
     * Provide a ConcreteEdgesGraph for tests in GraphInstanceTest.
     */
    @Override
    protected Graph<String> emptyInstance() {
        return new ConcreteEdgesGraph();
    }

    /*
     * Testing ConcreteEdgesGraph...
     */

    // Testing strategy for ConcreteEdgesGraph.toString()
    //   - Empty graph
    //   - Graph with vertices only (no edges)
    //   - Graph with vertices and weighted directed edges

    @Test
    public void testToStringEmpty() {
        Graph<String> g = emptyInstance();
        String out = g.toString();
        assertTrue(out.contains("Vertices:"));
        assertTrue(out.contains("Edges:"));
    }

    @Test
    public void testToStringVerticesAndEdges() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");
        g.set("A", "B", 5);
        String out = g.toString();
        assertTrue(out.contains("A"));
        assertTrue(out.contains("B"));
        assertTrue(out.contains("A -> B (5)"));
    }

    /*
     * Testing Edge...
     */

    // Testing strategy for Edge
    //   - Constructor: valid source/target/positive weight; invalid null source/target or negative weight
    //   - Getters: getSource(), getTarget(), getWeight()
    //   - toString(): matches "source -> target (weight)"

    @Test
    public void testEdgeGettersAndToString() {
        Edge e = new Edge("X", "Y", 12);
        assertEquals("X", e.getSource());
        assertEquals("Y", e.getTarget());
        assertEquals(12, e.getWeight());
        assertEquals("X -> Y (12)", e.toString());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeNullSourceThrows() {
        new Edge(null, "Y", 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeNullTargetThrows() {
        new Edge("X", null, 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEdgeNegativeWeightThrows() {
        new Edge("X", "Y", -3);
    }
}

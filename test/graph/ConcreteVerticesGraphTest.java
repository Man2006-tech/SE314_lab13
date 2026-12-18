/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Tests for ConcreteVerticesGraph.
 */
public class ConcreteVerticesGraphTest extends GraphInstanceTest {

    @Override
    protected Graph<String> emptyInstance() {
        return new ConcreteVerticesGraph();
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
        assertTrue(out.contains("5"));
    }
}

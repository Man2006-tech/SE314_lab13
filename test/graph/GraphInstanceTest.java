/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import static org.junit.Assert.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.junit.Test;

/**
 * Tests for instance methods of Graph.
 *
 * Testing strategy:
 * - add(v): absent vs duplicate vertex, return value, preserves existing vertices/edges.
 * - set(src, tgt, w): add new edge (w > 0), update existing edge (w > 0), remove edge (w == 0),
 *   auto-add missing vertices if specified by Graph<L> contract, return previous weight.
 * - remove(v): absent vs present vertex, removes incident incoming and outgoing edges.
 * - vertices(): empty vs non-empty, returned set is unmodifiable.
 * - sources(tgt) / targets(src): no edges, single edge, multiple edges, weights accurate.
 */
public abstract class GraphInstanceTest {

    /**
     * Overridden by implementation-specific test classes.
     * @return a new empty graph of the particular implementation being tested
     */
    protected abstract Graph<String> emptyInstance();

    @Test(expected = AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }

    @Test
    public void testInitialVerticesEmpty() {
        assertEquals("expected new graph to have no vertices",
                Collections.emptySet(), emptyInstance().vertices());
    }

    @Test
    public void testAddVertexAndPreventDuplicates() {
        Graph<String> g = emptyInstance();
        assertTrue(g.add("A"));
        assertTrue(g.add("B"));
        assertFalse("duplicate vertex should not be added", g.add("A"));
        Set<String> expected = new HashSet<>();
        expected.add("A");
        expected.add("B");
        assertEquals(expected, g.vertices());
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testVerticesUnmodifiable() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.vertices().add("B");
    }

    @Test
    public void testRemoveVertexAndIncidentEdges() {
        Graph<String> g = emptyInstance();
        assertFalse(g.remove("X"));

        g.add("A");
        g.add("B");
        g.add("C");
        g.set("A", "B", 5);
        g.set("C", "B", 2);
        g.set("B", "C", 9);

        assertTrue(g.remove("B"));
        assertFalse(g.vertices().contains("B"));
        assertTrue(g.targets("A").isEmpty());
        assertTrue(g.sources("C").isEmpty());
        assertTrue(g.targets("B").isEmpty());
        assertTrue(g.sources("B").isEmpty());
    }

    @Test
    public void testSetAddUpdateRemoveEdge() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");

        assertEquals(0, g.set("A", "B", 4));
        assertEquals(4, g.set("A", "B", 7));
        assertEquals(7, g.set("A", "B", 0));
        assertTrue(g.targets("A").isEmpty());
        assertTrue(g.sources("B").isEmpty());
    }

    @Test
    public void testSourcesAndTargets() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");
        g.add("C");

        g.set("A", "C", 3);
        g.set("B", "C", 6);
        g.set("C", "A", 1);

        Map<String, Integer> expectedSourcesC = new HashMap<>();
        expectedSourcesC.put("A", 3);
        expectedSourcesC.put("B", 6);
        assertEquals(expectedSourcesC, g.sources("C"));

        Map<String, Integer> expectedTargetsC = new HashMap<>();
        expectedTargetsC.put("A", 1);
        assertEquals(expectedTargetsC, g.targets("C"));
    }
}

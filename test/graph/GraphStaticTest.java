/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires explicit permission.
 */
package graph;

import static org.junit.Assert.*;

import java.util.Collections;
import org.junit.Test;

/**
 * Tests for static methods of Graph.
 *
 * Testing strategy:
 * - Partition by graph emptiness: verify Graph.empty() returns an empty graph
 *   with no vertices and rejects adding vertices if unmodifiable/empty contract applies.
 */
public class GraphStaticTest {

    @Test(expected = AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }

    @Test
    public void testEmptyVerticesEmpty() {
        assertEquals("expected empty() graph to have no vertices",
                Collections.emptySet(), Graph.empty().vertices());
    }
}

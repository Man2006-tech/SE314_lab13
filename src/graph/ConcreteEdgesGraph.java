/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * An implementation of Graph.
 *
 * <p>PS2 instructions: you MUST use the provided rep.
 */
public class ConcreteEdgesGraph implements Graph<String> {

    private final Set<String> vertices = new HashSet<>();
    private final List<Edge> edges = new ArrayList<>();

    // Abstraction function:
    //   AF(vertices, edges) = directed weighted graph with vertex set `vertices`
    //   and edges {(e.getSource(), e.getTarget(), e.getWeight()) | e in edges}.
    // Representation invariant:
    //   - vertices != null, edges != null
    //   - no null vertex labels in vertices
    //   - every edge e in edges has vertices.contains(e.getSource()) and vertices.contains(e.getTarget())
    //   - no two edges in edges have the same (source, target) pair
    //   - every edge has weight > 0
    // Safety from rep exposure:
    //   - `vertices` and `edges` are private and final
    //   - vertices() returns an unmodifiable defensive copy
    //   - sources() and targets() return fresh maps
    //   - Edge is immutable

    public ConcreteEdgesGraph() {
        checkRep();
    }

    private void checkRep() {
        assert vertices != null : "vertices must not be null";
        assert edges != null : "edges must not be null";
        Set<String> seenPairs = new HashSet<>();
        for (String v : vertices) {
            assert v != null : "vertex label must not be null";
        }
        for (Edge e : edges) {
            assert e != null : "edge must not be null";
            assert vertices.contains(e.getSource()) : "edge source not in vertices";
            assert vertices.contains(e.getTarget()) : "edge target not in vertices";
            assert e.getWeight() > 0 : "edge weight must be positive";
            String pairKey = e.getSource() + "\0" + e.getTarget();
            assert seenPairs.add(pairKey) : "duplicate edge for same source/target";
        }
    }

    @Override
    public boolean add(String vertex) {
        Objects.requireNonNull(vertex, "vertex must not be null");
        boolean added = vertices.add(vertex);
        checkRep();
        return added;
    }

    @Override
    public int set(String source, String target, int weight) {
        Objects.requireNonNull(source, "source must not be null");
        Objects.requireNonNull(target, "target must not be null");
        if (weight < 0) {
            throw new IllegalArgumentException("weight must be non-negative");
        }

        int previousWeight = 0;
        Iterator<Edge> it = edges.iterator();
        while (it.hasNext()) {
            Edge e = it.next();
            if (e.getSource().equals(source) && e.getTarget().equals(target)) {
                previousWeight = e.getWeight();
                it.remove();
                break;
            }
        }

        if (weight > 0) {
            vertices.add(source);
            vertices.add(target);
            edges.add(new Edge(source, target, weight));
        }

        checkRep();
        return previousWeight;
    }

    @Override
    public boolean remove(String vertex) {
        if (vertex == null || !vertices.remove(vertex)) {
            checkRep();
            return false;
        }
        edges.removeIf(e -> e.getSource().equals(vertex) || e.getTarget().equals(vertex));
        checkRep();
        return true;
    }

    @Override
    public Set<String> vertices() {
        return Collections.unmodifiableSet(new HashSet<>(vertices));
    }

    @Override
    public Map<String, Integer> sources(String target) {
        Map<String, Integer> result = new HashMap<>();
        for (Edge e : edges) {
            if (e.getTarget().equals(target)) {
                result.put(e.getSource(), e.getWeight());
            }
        }
        return result;
    }

    @Override
    public Map<String, Integer> targets(String source) {
        Map<String, Integer> result = new HashMap<>();
        for (Edge e : edges) {
            if (e.getSource().equals(source)) {
                result.put(e.getTarget(), e.getWeight());
            }
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vertices: ").append(vertices).append("; Edges: [");
        for (int i = 0; i < edges.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(edges.get(i));
        }
        sb.append("]");
        return sb.toString();
    }
}

/**
 * Immutable weighted directed edge between two String vertices.
 * This class is internal to the rep of ConcreteEdgesGraph.
 */
class Edge {

    private final String source;
    private final String target;
    private final int weight;

    // Abstraction function:
    //   AF(source, target, weight) = directed edge from `source` to `target` with `weight`.
    // Representation invariant:
    //   - source != null, target != null
    //   - weight > 0
    // Safety from rep exposure:
    //   - all fields are private, final, and immutable (String, int)

    public Edge(String source, String target, int weight) {
        if (source == null || target == null || weight < 0) {
            throw new IllegalArgumentException("invalid edge arguments");
        }
        this.source = source;
        this.target = target;
        this.weight = weight;
        checkRep();
    }

    private void checkRep() {
        assert source != null : "source must not be null";
        assert target != null : "target must not be null";
        assert weight > 0 : "weight must be positive";
    }

    public String getSource() {
        return source;
    }

    public String getTarget() {
        return target;
    }

    public int getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return source + " -> " + target + " (" + weight + ")";
    }
}

/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * An implementation of Graph.
 *
 * <p>PS2 instructions: you MUST use the provided rep.
 */
public class ConcreteVerticesGraph implements Graph<String> {

    private final List<Vertex> vertices = new ArrayList<>();

    // Abstraction function:
    //   AF(vertices) = directed weighted graph with vertex set {v.getLabel() | v in vertices}
    //   and edges {(v.getLabel(), target, weight) | v in vertices, (target -> weight) in v.getTargets()}.
    // Representation invariant:
    //   - vertices != null, no null elements
    //   - unique vertex labels across `vertices`
    //   - every edge target exists in `vertices` and has weight > 0
    // Safety from rep exposure:
    //   - `vertices` is private and final
    //   - Vertex objects are never leaked directly from public methods
    //   - vertices() returns an unmodifiable set; sources() and targets() return fresh maps

    public ConcreteVerticesGraph() {
        checkRep();
    }

    private void checkRep() {
        assert vertices != null : "vertices must not be null";
        Set<String> seen = new HashSet<>();
        for (Vertex v : vertices) {
            assert v != null : "vertex must not be null";
            assert seen.add(v.getLabel()) : "duplicate vertex label";
        }
        for (Vertex v : vertices) {
            for (Map.Entry<String, Integer> entry : v.getTargets().entrySet()) {
                assert seen.contains(entry.getKey()) : "edge target not in vertices";
                assert entry.getValue() != null && entry.getValue() > 0 : "edge weight must be positive";
            }
        }
    }

    private Vertex findVertex(String label) {
        for (Vertex v : vertices) {
            if (v.getLabel().equals(label)) {
                return v;
            }
        }
        return null;
    }

    @Override
    public boolean add(String vertex) {
        Objects.requireNonNull(vertex, "vertex must not be null");
        if (findVertex(vertex) != null) {
            checkRep();
            return false;
        }
        vertices.add(new Vertex(vertex));
        checkRep();
        return true;
    }

    @Override
    public int set(String source, String target, int weight) {
        Objects.requireNonNull(source, "source must not be null");
        Objects.requireNonNull(target, "target must not be null");
        if (weight < 0) {
            throw new IllegalArgumentException("weight must be non-negative");
        }

        Vertex srcVertex = findVertex(source);
        int previousWeight = 0;

        if (weight == 0) {
            if (srcVertex != null) {
                previousWeight = srcVertex.removeTarget(target);
            }
            checkRep();
            return previousWeight;
        }

        if (srcVertex == null) {
            srcVertex = new Vertex(source);
            vertices.add(srcVertex);
        }
        if (findVertex(target) == null) {
            vertices.add(new Vertex(target));
        }

        previousWeight = srcVertex.setTarget(target, weight);
        checkRep();
        return previousWeight;
    }

    @Override
    public boolean remove(String vertex) {
        if (vertex == null) {
            checkRep();
            return false;
        }
        Vertex targetVertex = findVertex(vertex);
        if (targetVertex == null) {
            checkRep();
            return false;
        }
        vertices.remove(targetVertex);
        for (Vertex v : vertices) {
            v.removeTarget(vertex);
        }
        checkRep();
        return true;
    }

    @Override
    public Set<String> vertices() {
        Set<String> labels = new HashSet<>();
        for (Vertex v : vertices) {
            labels.add(v.getLabel());
        }
        return Collections.unmodifiableSet(labels);
    }

    @Override
    public Map<String, Integer> sources(String target) {
        Map<String, Integer> result = new HashMap<>();
        for (Vertex v : vertices) {
            Integer w = v.getTargets().get(target);
            if (w != null) {
                result.put(v.getLabel(), w);
            }
        }
        return result;
    }

    @Override
    public Map<String, Integer> targets(String source) {
        Vertex srcVertex = findVertex(source);
        if (srcVertex == null) {
            return new HashMap<>();
        }
        return srcVertex.getTargets();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vertices: [");
        for (int i = 0; i < vertices.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(vertices.get(i));
        }
        sb.append("]");
        return sb.toString();
    }
}

/**
 * Mutable vertex holding outgoing weighted directed edges.
 * This class is internal to the rep of ConcreteVerticesGraph.
 */
class Vertex {

    private final String label;
    private final Map<String, Integer> outgoing = new HashMap<>();

    // Abstraction function:
    //   AF(label, outgoing) = vertex `label` with outgoing edges {(target, weight) in outgoing}.
    // Representation invariant:
    //   - label != null
    //   - outgoing != null, no null keys/values, all weights > 0
    // Safety from rep exposure:
    //   - `label` and `outgoing` are private and final
    //   - getTargets() returns a defensive copy

    public Vertex(String label) {
        this.label = Objects.requireNonNull(label, "label must not be null");
        checkRep();
    }

    private void checkRep() {
        assert label != null : "label must not be null";
        assert outgoing != null : "outgoing must not be null";
        for (Map.Entry<String, Integer> e : outgoing.entrySet()) {
            assert e.getKey() != null : "target must not be null";
            assert e.getValue() != null && e.getValue() > 0 : "weight must be positive";
        }
    }

    public String getLabel() {
        return label;
    }

    public int setTarget(String target, int weight) {
        Objects.requireNonNull(target, "target must not be null");
        if (weight <= 0) {
            throw new IllegalArgumentException("weight must be positive");
        }
        Integer prev = outgoing.put(target, weight);
        checkRep();
        return prev == null ? 0 : prev;
    }

    public int removeTarget(String target) {
        Integer prev = outgoing.remove(target);
        checkRep();
        return prev == null ? 0 : prev;
    }

    public Map<String, Integer> getTargets() {
        return new HashMap<>(outgoing);
    }

    @Override
    public String toString() {
        return label + " -> " + outgoing;
    }
}

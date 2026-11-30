package Algorithm_of_BronKerbosch;

import java.util.*;

class BronKerbosch {

    public static List<Set<Integer>> findMaximalCliques(List<Set<Integer>> adj) {
        int n = adj.size();
        List<Set<Integer>> graph = new ArrayList<>();
        for (int u = 0; u < n; u++) {
            Set<Integer> neighbors = new HashSet<>(adj.get(u));
            neighbors.remove(u);
            graph.add(neighbors);
        }

        Set<Integer> R = new HashSet<>();
        Set<Integer> P = new HashSet<>();
        Set<Integer> X = new HashSet<>();
        for (int v = 0; v < n; v++) {
            P.add(v);
        }

        List<Set<Integer>> cliques = new ArrayList<>();
        bronKerboschPivot(R, P, X, graph, cliques);
        return cliques;
    }

    private static void bronKerboschPivot(Set<Integer> R, Set<Integer> P, Set<Integer> X,
                                          List<Set<Integer>> graph, List<Set<Integer>> cliques) {
        if (P.isEmpty() && X.isEmpty()) {
            cliques.add(new HashSet<>(R));
            return;
        }

        int pivot = choosePivot(P, X, graph);
        Set<Integer> candidates = new HashSet<>(P);
        if (pivot != -1) {
            candidates.removeAll(graph.get(pivot));
        }

        for (Integer v : candidates) {
            Set<Integer> newR = new HashSet<>(R);
            newR.add(v);
            Set<Integer> newP = intersection(P, graph.get(v));
            Set<Integer> newX = intersection(X, graph.get(v));

            bronKerboschPivot(newR, newP, newX, graph, cliques);

            P.remove(v);
            X.add(v);
        }
    }

    private static int choosePivot(Set<Integer> P, Set<Integer> X, List<Set<Integer>> graph) {
        Set<Integer> union = new HashSet<>(P);
        union.addAll(X);
        int pivot = -1;
        int maxDegree = -1;
        for (Integer v : union) {
            int degree = graph.get(v).size();
            if (degree > maxDegree) {
                maxDegree = degree;
                pivot = v;
            }
        }
        return pivot;
    }

    private static Set<Integer> intersection(Set<Integer> base, Set<Integer> neighbors) {
        Set<Integer> result = new HashSet<>();
        for (Integer v : base) {
            if (neighbors.contains(v)) {
                result.add(v);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int n = 5;
        List<Set<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new HashSet<>());
        }

        adj.get(0).addAll(Arrays.asList(1, 2));
        adj.get(1).addAll(Arrays.asList(0, 2, 3));
        adj.get(2).addAll(Arrays.asList(0, 1, 3));
        adj.get(3).addAll(Arrays.asList(1, 2, 4));
        adj.get(4).add(3);

        List<Set<Integer>> cliques = findMaximalCliques(adj);

        System.out.println("Все клики:");
        for (Set<Integer> clique : cliques) {
            System.out.println(clique);
        }

        int maxSize = cliques.stream().mapToInt(Set::size).max().orElse(0);
        System.out.println("\nМаксимальные клики (размер " + maxSize + ")");
        for (Set<Integer> clique : cliques) {
            if (clique.size() == maxSize) {
                System.out.println(clique);
            }
        }
    }
}
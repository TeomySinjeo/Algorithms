package Graph_Coloring;

import java.util.*;

class GraphColoring {
    private int vertices;
    private List<List<Integer>> adj;

    public GraphColoring(int vertices) {
        this.vertices = vertices;
        this.adj = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            adj.add(new ArrayList<>());
        }
    }

    public void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    public int[] greedyColoring() {
        int[] result = new int[vertices];
        Arrays.fill(result, -1);
        result[0] = 0;

        boolean[] available = new boolean[vertices];
        Arrays.fill(available, true);

        for (int u = 1; u < vertices; u++) {
            for (int neighbor : adj.get(u)) {
                if (result[neighbor] != -1) {
                    available[result[neighbor]] = false;
                }
            }

            int color;
            for (color = 0; color < vertices; color++) {
                if (available[color]) break;
            }

            result[u] = color;
            Arrays.fill(available, true);
        }

        return result;
    }

    public static void main(String[] args) {
        GraphColoring g = new GraphColoring(5);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 3);
        g.addEdge(3, 4);

        int[] colors = g.greedyColoring();
        System.out.println("Раскраска графа:");
        for (int i = 0; i < colors.length; i++) {
            System.out.println("Вершина " + i + " -> Цвет " + colors[i]);
        }
        int maxColor = Arrays.stream(colors).max().getAsInt();
        System.out.println("Использовано цветов: " + (maxColor + 1));
    }
}
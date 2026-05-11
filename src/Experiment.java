import java.util.Random;

public class Experiment {

    private long[] bfsTimes;
    private long[] dfsTimes;
    private int[] graphSizes = {10, 30, 100};

    public Experiment() {
        bfsTimes = new long[graphSizes.length];
        dfsTimes = new long[graphSizes.length];
    }

    public void runTraversals(Graph g, boolean printTraversal) {
        if (printTraversal) {
            g.bfs(0);
            g.dfs(0);
        }
    }


    public void runMultipleTests() {
        Random random = new Random(42);

        for (int i = 0; i < graphSizes.length; i++) {
            int size = graphSizes[i];
            Graph g = buildRandomGraph(size, random);

            boolean isSmall = (size == 10);

            if (isSmall) {
                System.out.println("\n--- Small Graph (" + size + " vertices) ---");
                g.printGraph();
            } else {
                System.out.println("\n--- Graph with " + size + " vertices ---");
            }


            long bfsStart = System.nanoTime();
            if (isSmall) {
                g.bfs(0);
            } else {

                runBfsSilent(g, 0);
            }
            long bfsEnd = System.nanoTime();
            bfsTimes[i] = bfsEnd - bfsStart;


            long dfsStart = System.nanoTime();
            if (isSmall) {
                g.dfs(0);
            } else {
                runDfsSilent(g, 0);
            }
            long dfsEnd = System.nanoTime();
            dfsTimes[i] = dfsEnd - dfsStart;
        }
    }


    private void runBfsSilent(Graph g, int start) {
        java.util.Set<Integer> visited = new java.util.HashSet<>();
        java.util.Queue<Integer> queue = new java.util.LinkedList<>();
        queue.add(start);
        visited.add(start);
        while (!queue.isEmpty()) {
            int current = queue.poll();
            for (int neighbor : g.getAdjacencyList().getOrDefault(current, new java.util.ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }


    private void runDfsSilent(Graph g, int start) {
        java.util.Set<Integer> visited = new java.util.HashSet<>();
        dfsSilentHelper(g, start, visited);
    }

    private void dfsSilentHelper(Graph g, int current, java.util.Set<Integer> visited) {
        visited.add(current);
        for (int neighbor : g.getAdjacencyList().getOrDefault(current, new java.util.ArrayList<>())) {
            if (!visited.contains(neighbor)) {
                dfsSilentHelper(g, neighbor, visited);
            }
        }
    }


    public void printResults() {
        System.out.println("\n========== Performance Results ==========");
        System.out.printf("%-15s %-20s %-20s%n", "Graph Size", "BFS Time (ns)", "DFS Time (ns)");
        System.out.println("-----------------------------------------");
        for (int i = 0; i < graphSizes.length; i++) {
            System.out.printf("%-15d %-20d %-20d%n", graphSizes[i], bfsTimes[i], dfsTimes[i]);
        }
    }


    private Graph buildRandomGraph(int size, Random random) {
        Graph g = new Graph();


        for (int i = 0; i < size; i++) {
            g.addVertex(new Vertex(i));
        }

        for (int i = 0; i < size; i++) {
            int edgeCount = 2 + random.nextInt(3); // 2, 3, or 4 edges
            for (int j = 0; j < edgeCount; j++) {
                int to = random.nextInt(size);
                if (to != i) {
                    g.addEdge(i, to);
                }
            }
        }

        return g;
    }
}
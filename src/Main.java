public class Main {
    public static void main(String[] args) {

        System.out.println("=== Graph Traversal and Representation System ===\n");

        System.out.println("--- Small Graph (10 vertices) ---");
        Graph smallGraph = new Graph();

        for (int i = 0; i < 10; i++) {
            smallGraph.addVertex(new Vertex(i));
        }


        smallGraph.addEdge(0, 1);
        smallGraph.addEdge(0, 2);
        smallGraph.addEdge(1, 3);
        smallGraph.addEdge(1, 4);
        smallGraph.addEdge(2, 5);
        smallGraph.addEdge(2, 6);
        smallGraph.addEdge(3, 7);
        smallGraph.addEdge(4, 8);
        smallGraph.addEdge(5, 9);

        smallGraph.printGraph();


        long start = System.nanoTime();
        smallGraph.bfs(0);
        long end = System.nanoTime();
        System.out.println("BFS time: " + (end - start) + " ns");
        start = System.nanoTime();
        smallGraph.dfs(0);
        end = System.nanoTime();
        System.out.println("DFS time: " + (end - start) + " ns");
        System.out.println("\n=== Experiments on Multiple Graph Sizes ===");
        Experiment experiment = new Experiment();
        experiment.runMultipleTests();
        experiment.printResults();
    }
}
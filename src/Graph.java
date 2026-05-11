import java.util.*;

public class Graph {

    private Map<Integer, List<Integer>> adjacencyList;
    private Map<Integer, Vertex> vertices;

    public Graph() {
        adjacencyList = new HashMap<>();
        vertices = new HashMap<>();
    }


    public void addVertex(Vertex v) {
        vertices.put(v.getId(), v);
        adjacencyList.putIfAbsent(v.getId(), new ArrayList<>());
    }


    public void addEdge(int from, int to) {
        // Make sure both vertices exist
        if (!adjacencyList.containsKey(from) || !adjacencyList.containsKey(to)) {
            System.out.println("Error: vertex not found for edge " + from + " -> " + to);
            return;
        }
        adjacencyList.get(from).add(to);
    }


    public void printGraph() {
        System.out.println("Graph (Adjacency List):");
        for (Map.Entry<Integer, List<Integer>> entry : adjacencyList.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
    }


    public void bfs(int start) {
        if (!adjacencyList.containsKey(start)) {
            System.out.println("Start vertex not found.");
            return;
        }

        Set<Integer> visited = new LinkedHashSet<>();
        Queue<Integer> queue = new LinkedList<>();


        queue.add(start);
        visited.add(start);

        System.out.print("BFS traversal: ");

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");


            for (int neighbor : adjacencyList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }


    public void dfs(int start) {
        if (!adjacencyList.containsKey(start)) {
            System.out.println("Start vertex not found.");
            return;
        }

        Set<Integer> visited = new LinkedHashSet<>();
        System.out.print("DFS traversal: ");
        dfsHelper(start, visited);
        System.out.println();
    }


    private void dfsHelper(int current, Set<Integer> visited) {
        visited.add(current);
        System.out.print(current + " ");


        for (int neighbor : adjacencyList.get(current)) {
            if (!visited.contains(neighbor)) {
                dfsHelper(neighbor, visited);
            }
        }
    }

    public Map<Integer, List<Integer>> getAdjacencyList() {
        return adjacencyList;
    }

    public int getVertexCount() {
        return vertices.size();
    }
}

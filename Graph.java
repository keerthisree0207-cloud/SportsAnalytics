import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Graph {

    private int vertices;
    private ArrayList<ArrayList<Integer>> adjList;

    public Graph(int vertices) {
        this.vertices = vertices;
        adjList = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    // Add undirected edge
    public void addEdge(int source, int destination) {

        if (source < 0 || destination < 0 ||
            source >= vertices || destination >= vertices)
            return;

        adjList.get(source).add(destination);
        adjList.get(destination).add(source);
    }

    // Display graph
    public void displayGraph(ArrayList<Athlete> athletes) {

        System.out.println("\n========== TOURNAMENT GRAPH ==========");

        for (int i = 0; i < vertices; i++) {

            System.out.print(athletes.get(i).getName() + " -> ");

            for (int neighbour : adjList.get(i)) {
                System.out.print(athletes.get(neighbour).getName() + " ");
            }

            System.out.println();
        }
    }

    // BFS Traversal
    public void bfs(int start, ArrayList<Athlete> athletes) {

        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.offer(start);

        System.out.println("\nBFS Traversal");

        while (!queue.isEmpty()) {

            int current = queue.poll();
            System.out.println(athletes.get(current).getName());

            for (int next : adjList.get(current)) {

                if (!visited[next]) {
                    visited[next] = true;
                    queue.offer(next);
                }
            }
        }
    }

    // DFS Traversal
    public void dfs(int start, ArrayList<Athlete> athletes) {

        boolean[] visited = new boolean[vertices];
        Stack<Integer> stack = new Stack<>();

        stack.push(start);

        System.out.println("\nDFS Traversal");

        while (!stack.isEmpty()) {

            int current = stack.pop();

            if (visited[current])
                continue;

            visited[current] = true;

            System.out.println(athletes.get(current).getName());

            ArrayList<Integer> neighbours = adjList.get(current);

            for (int i = neighbours.size() - 1; i >= 0; i--) {

                int next = neighbours.get(i);

                if (!visited[next]) {
                    stack.push(next);
                }
            }
        }
    }

    public ArrayList<ArrayList<Integer>> getAdjList() {
        return adjList;
    }

    public int getVertices() {
        return vertices;
    }
}

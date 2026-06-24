import java.util.ArrayList;

public class TournamentManager {

    private AVLTree avlTree;
    private Graph graph;

    public TournamentManager(AVLTree avlTree) {
        this.avlTree = avlTree;
    }

    // Build a simple tournament graph automatically
    public void buildTournament() {

        ArrayList<Athlete> athletes = avlTree.getAthletes();

        if (athletes.size() < 2) {
            System.out.println("\nAt least 2 athletes are required.");
            graph = null;
            return;
        }

        graph = new Graph(athletes.size());

        // Connect consecutive athletes
        for (int i = 0; i < athletes.size() - 1; i++) {
            graph.addEdge(i, i + 1);
        }

        // Extra connections for richer traversal
        if (athletes.size() > 3) {
            graph.addEdge(0, athletes.size() - 1);
        }

        if (athletes.size() > 4) {
            graph.addEdge(1, 3);
        }

        System.out.println("\nTournament graph created successfully.");
    }

    public void displayTournament() {

        if (graph == null) {
            buildTournament();
            if (graph == null) return;
        }

        graph.displayGraph(avlTree.getAthletes());
    }

    public void performBFS() {

        if (graph == null) {
            buildTournament();
            if (graph == null) return;
        }

        graph.bfs(0, avlTree.getAthletes());
    }

    public void performDFS() {

        if (graph == null) {
            buildTournament();
            if (graph == null) return;
        }

        graph.dfs(0, avlTree.getAthletes());
    }

    // Prim's MST (unweighted demonstration)
    public void performMST() {

        if (graph == null) {
            buildTournament();
            if (graph == null) return;
        }

        ArrayList<ArrayList<Integer>> adj = graph.getAdjList();
        boolean[] visited = new boolean[graph.getVertices()];

        System.out.println("\nMinimum Spanning Tree (Prim's)");

        visited[0] = true;
        int edges = 0;

        while (edges < graph.getVertices() - 1) {

            boolean found = false;

            for (int i = 0; i < adj.size(); i++) {

                if (!visited[i])
                    continue;

                for (int next : adj.get(i)) {

                    if (!visited[next]) {

                        System.out.println(
                            avlTree.getAthletes().get(i).getName()
                            + " --> "
                            + avlTree.getAthletes().get(next).getName());

                        visited[next] = true;
                        edges++;
                        found = true;
                        break;
                    }
                }

                if (found)
                    break;
            }

            if (!found)
                break;
        }
    }

    public Graph getGraph() {
        return graph;
    }
}

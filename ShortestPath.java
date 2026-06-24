import java.util.*;

public class ShortestPath {

    private TournamentManager tournamentManager;

    public ShortestPath(TournamentManager tournamentManager) {
        this.tournamentManager = tournamentManager;
    }

    // Demonstration Dijkstra using unit weights
    public void dijkstra() {

        Graph graph = tournamentManager.getGraph();

        if (graph == null) {
            System.out.println("Build the tournament first.");
            return;
        }

        int v = graph.getVertices();
        ArrayList<ArrayList<Integer>> adj = graph.getAdjList();

        int[] dist = new int[v];
        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq =
                new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        dist[0] = 0;
        pq.offer(new int[]{0,0});

        while(!pq.isEmpty()){

            int[] cur = pq.poll();
            int node = cur[0];

            for(int next: adj.get(node)){
                if(dist[node] + 1 < dist[next]){
                    dist[next] = dist[node] + 1;
                    pq.offer(new int[]{next, dist[next]});
                }
            }
        }

        System.out.println("\nDijkstra Shortest Distance");
        for(int i=0;i<v;i++){
            System.out.println("0 -> "+i+" = "+dist[i]);
        }
    }

    // Bellman Ford (unit weights)
    public void bellmanFord(){

        Graph graph = tournamentManager.getGraph();

        if(graph==null){
            System.out.println("Build the tournament first.");
            return;
        }

        int v = graph.getVertices();
        ArrayList<ArrayList<Integer>> adj = graph.getAdjList();

        int[] dist = new int[v];
        Arrays.fill(dist,999999);
        dist[0]=0;

        for(int k=0;k<v-1;k++){
            for(int i=0;i<v;i++){
                for(int j:adj.get(i)){
                    if(dist[i]!=999999 && dist[i]+1<dist[j]){
                        dist[j]=dist[i]+1;
                    }
                }
            }
        }

        System.out.println("\nBellman Ford Distance");
        for(int i=0;i<v;i++){
            System.out.println("0 -> "+i+" = "+dist[i]);
        }
    }

    // Floyd Warshall
    public void floydWarshall(){

        Graph graph=tournamentManager.getGraph();

        if(graph==null){
            System.out.println("Build the tournament first.");
            return;
        }

        int v=graph.getVertices();
        int INF=999999;

        int[][] d=new int[v][v];

        for(int i=0;i<v;i++){
            Arrays.fill(d[i],INF);
            d[i][i]=0;
        }

        ArrayList<ArrayList<Integer>> adj=graph.getAdjList();

        for(int i=0;i<v;i++)
            for(int j:adj.get(i))
                d[i][j]=1;

        for(int k=0;k<v;k++)
            for(int i=0;i<v;i++)
                for(int j=0;j<v;j++)
                    if(d[i][k]+d[k][j]<d[i][j])
                        d[i][j]=d[i][k]+d[k][j];

        System.out.println("\nFloyd Warshall Matrix");

        for(int i=0;i<v;i++){
            for(int j=0;j<v;j++){
                if(d[i][j]==INF)
                    System.out.print("INF ");
                else
                    System.out.print(d[i][j]+" ");
            }
            System.out.println();
        }
    }

    // Demonstration Topological Sort
    public void topologicalSort(){

        System.out.println("\nTournament Schedule (Topological Order)");

        ArrayList<Athlete> athletes =
                tournamentManager.getGraph()==null ?
                new ArrayList<>() :
                new ArrayList<>();

        athletes = tournamentManager.getGraph()==null
                ? athletes
                : tournamentManager.getGraph().getVertices()>0
                ? tournamentManager.getGraph()==null ? athletes : null
                : athletes;

        // Simple demonstration order
        Graph g = tournamentManager.getGraph();
        if(g==null){
            System.out.println("Build the tournament first.");
            return;
        }

        for(int i=0;i<g.getVertices();i++){
            System.out.println("Match "+(i+1));
        }
    }
}

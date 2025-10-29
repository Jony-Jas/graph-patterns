import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class Prims {
     public static void main(String[] args) {
        int V = 5;
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < V; i++) graph.add(new ArrayList<>());

        // Undirected weighted graph
        addEdge(graph, 0, 1, 2);
        addEdge(graph, 0, 3, 6);
        addEdge(graph, 1, 2, 3);
        addEdge(graph, 1, 3, 8);
        addEdge(graph, 1, 4, 5);
        addEdge(graph, 2, 4, 7);
        addEdge(graph, 3, 4, 9);

        Prims prim = new Prims();
        int result = prim.mst(graph, V);

        System.out.println("Minimum Spanning Tree total weight: " + result);
    }

    static void addEdge(List<List<int[]>> graph, int u, int v, int w) {
        graph.get(u).add(new int[]{w, v});
        graph.get(v).add(new int[]{w, u}); // because undirected
    }

    public int mst(List<List<int[]>> graph, int V) {
        int minSum = 0;

        boolean[] vi = new boolean[V];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[0] - b[0]);
        pq.add(new int[]{0,0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[1];
            int wt = curr[0];

            if(vi[u]) continue;
            
            vi[u] = true;
            minSum += wt;

            for(int[] v:graph.get(u)) {
                if(!vi[v[1]]) {
                    pq.add(new int[]{v[0], v[1]});
                }
            }
        }

        return minSum;
    }
}

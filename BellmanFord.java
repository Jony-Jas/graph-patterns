import java.util.Arrays;

public class BellmanFord {
    private static int[] findShortest(int start, int V, int[][] edges) {
        int[] ans = new int[V];
        Arrays.fill(ans, Integer.MAX_VALUE);
        ans[start] = 0;

        for (int i = 0; i < V - 1; i++) {
            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];

                if (ans[u] != Integer.MAX_VALUE && ans[v] > ans[u] + wt) {
                    ans[v] = ans[u] + wt;
                }
            }
        }

        // Check for negative cycle
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];
            if (ans[u] != Integer.MAX_VALUE && ans[v] > ans[u] + wt) {
                throw new RuntimeException("Cycle Found");
            }
        }


        return ans;
    }
    public static void main(String[] args) {
        int V = 5;

        // Edge list representation: {source, destination, weight}
        int[][] edges = new int[][] {
            {1, 3, 2},    
            {4, 3, -1},   
            {2, 4, 1},    
            {1, 2, 1},    
            {0, 1, 5}     
        };

        // Source vertex for Bellman-Ford algorithm
        int src = 0;

        // Run Bellman-Ford algorithm from the source vertex
        int[] ans = findShortest(src, V, edges);

        // Print shortest distances from the source to all vertices
        for (int dist : ans) 
            System.out.print(dist + " ");
    }
}

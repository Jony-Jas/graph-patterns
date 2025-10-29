import java.util.*;

public class Dijkstra {
    public int[] shortestDistance(int start, int n, List<List<int[]>> adjList) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[start] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[0] - b[0]);
        pq.add(new int[]{0, start});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int d = curr[0];
            int u = curr[1];

            if (d > dist[u]) continue; // skip outdated distances

            for (int[] neighbor : adjList.get(u)) {
                int v = neighbor[0];
                int w = neighbor[1];
                int newD = d + w;

                if (newD < dist[v]) {
                    dist[v] = newD;
                    pq.add(new int[]{newD, v});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        // Example: Graph with 5 nodes (0 to 4)
        int n = 5;
        List<List<int[]>> adjList = new ArrayList<>();
        for (int i = 0; i < n; i++) adjList.add(new ArrayList<>());

        // Add edges: (u -> v, weight)
        adjList.get(0).add(new int[]{1, 2});
        adjList.get(0).add(new int[]{2, 4});
        adjList.get(1).add(new int[]{2, 1});
        adjList.get(1).add(new int[]{3, 7});
        adjList.get(2).add(new int[]{4, 3});
        adjList.get(3).add(new int[]{4, 1});

        Dijkstra d = new Dijkstra();
        int start = 0;
        int[] dist = d.shortestDistance(start, n, adjList);

        System.out.println("Shortest distances from node " + start + ":");
        for (int i = 0; i < n; i++) {
            System.out.println("To node " + i + " = " + (dist[i] == Integer.MAX_VALUE ? "INF" : dist[i]));
        }
    }
}

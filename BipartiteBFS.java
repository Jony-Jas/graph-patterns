import java.util.*;

public class BipartiteBFS {
    public static void main(String[] args) {
        int n = 7;
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
        for (int i = 0; i <= n; i++) adjList.add(new ArrayList<>());

        adjList.get(1).addAll(Arrays.asList(2, 4));
        adjList.get(2).addAll(Arrays.asList(1, 3));
        adjList.get(3).addAll(Arrays.asList(2, 4));
        adjList.get(4).addAll(Arrays.asList(1, 3));
        adjList.get(5).addAll(Arrays.asList(6, 7));
        adjList.get(6).addAll(Arrays.asList(5, 7));
        adjList.get(7).addAll(Arrays.asList(5, 6));

        int[] color = new int[n + 1];
        Arrays.fill(color, -1);

        boolean isBipartite = true;
        for (int i = 1; i <= n; i++) {
            if (color[i] == -1) {
                if (!isBipartiteComponent(i, adjList, color)) {
                    isBipartite = false;
                    break;
                }
            }
        }

        System.out.println("Graph is bipartite: " + isBipartite);
    }

    static boolean isBipartiteComponent(int v, ArrayList<ArrayList<Integer>> list, int[] color) {
        Queue<Integer> q = new LinkedList<>();
        color[v] = 1;
        q.add(v);

        while (!q.isEmpty()) {
            int node = q.poll();
            for (int neighbor : list.get(node)) {
                if (color[neighbor] == -1) {
                    color[neighbor] = 1 - color[node];
                    q.add(neighbor);
                } else if (color[neighbor] == color[node]) {
                    return false;
                }
            }
        }
        return true;
    }
}

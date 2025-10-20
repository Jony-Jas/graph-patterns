import java.util.*;

public class BipartiteDFS {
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
                if (!dfsCheck(i, 1, color, adjList)) {
                    isBipartite = false;
                    break;
                }
            }
        }

        System.out.println("Graph is bipartite: " + isBipartite);
    }

    static boolean dfsCheck(int node, int col, int[] color, ArrayList<ArrayList<Integer>> adjList) {
        color[node] = col;

        for (int neighbor : adjList.get(node)) {
            if (color[neighbor] == -1) {
                if (!dfsCheck(neighbor, 1 - col, color, adjList))
                    return false;
            } else if (color[neighbor] == color[node]) {
                return false;
            }
        }
        return true;
    }
}

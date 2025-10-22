import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class DFSTopoSort {

    private List<Integer> topoSort(ArrayList<ArrayList<Integer>> adjList, int V) {
        Stack<Integer> st = new Stack<>();
        boolean[] vi = new boolean[V + 1];

        for (int i = 1; i <= V; i++) {
            if (!vi[i]) {
                sortDfs(i, st, vi, adjList);
            }
        }

        List<Integer> res = new ArrayList<>();
        while (!st.isEmpty()) {
            res.add(st.pop());
        }
        return res;
    }

    private void sortDfs(int node, Stack<Integer> st, boolean[] vi, ArrayList<ArrayList<Integer>> adjList) {
        vi[node] = true;

        for (int vertex : adjList.get(node)) {
            if (!vi[vertex]) {
                sortDfs(vertex, st, vi, adjList);
            }
        }

        st.push(node);
    }

    public static void main(String[] args) {
        int n = 6;
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
        for (int i = 0; i <= n; i++) adjList.add(new ArrayList<>());

        // Example DAG:
        // 1 → 2, 1 → 3
        // 2 → 4
        // 3 → 4
        // 4 → 5
        // 5 → 6
        adjList.get(1).add(2);
        adjList.get(1).add(3);
        adjList.get(2).add(4);
        adjList.get(3).add(4);
        adjList.get(4).add(5);
        adjList.get(5).add(6);

        DFSTopoSort obj = new DFSTopoSort();
        List<Integer> result = obj.topoSort(adjList, n);

        System.out.println("Topological Order: " + result);
    }
}

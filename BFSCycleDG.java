import java.util.*;

public class BFSCycleDG { // using Kahn's Algorithm
    public boolean findCycle(int n, List<List<Integer>> adjList) {
        int[] indegree = new int[n + 1];

        // Step 1: Calculate indegree of all nodes
        for (int i = 1; i <= n; i++) {
            for (int neighbor : adjList.get(i)) {
                indegree[neighbor]++;
            }
        }

        // Step 2: Add nodes with indegree 0 to the queue
        Queue<Integer> q = new LinkedList<>();
        for (int i = 1; i <= n; i++) {
            if (indegree[i] == 0) q.add(i);
        }

        int count = 0; // count of nodes processed

        // Step 3: BFS (Kahn’s algorithm)
        while (!q.isEmpty()) {
            int node = q.poll();
            count++;

            for (int neighbor : adjList.get(node)) {
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) q.add(neighbor);
            }
        }

        // Step 4: if not all nodes processed → cycle exists
        return count != n;
    }

    public static void main(String[] args) {
        int n = 6;
        List<List<Integer>> adjList = new ArrayList<>();
        for (int i = 0; i <= n; i++) adjList.add(new ArrayList<>());

        // Example 1: Graph with a cycle
        // 1 → 2 → 3 → 4 → 2 (cycle)
        adjList.get(1).add(2);
        adjList.get(2).add(3);
        adjList.get(3).add(4);
        adjList.get(4).add(2);

        // Example 2: Uncomment below for acyclic graph
        /*
        adjList.get(1).add(2);
        adjList.get(2).add(3);
        adjList.get(3).add(4);
        adjList.get(4).add(5);
        */

        BFSCycleDG obj = new BFSCycleDG();
        boolean hasCycle = obj.findCycle(n, adjList);

        if (hasCycle)
            System.out.println("Cycle detected in directed graph!");
        else
            System.out.println("No cycle detected (DAG).");
    }
}

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BFSTopoSort { //Kahn's algo

    private List<Integer> topoSort(ArrayList<ArrayList<Integer>> adjList, int V) {
        int[] inorder = new int[V+1];

        for(int i=0;i<=V;i++) {
            for(int node:adjList.get(i)) {
                inorder[node]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        List<Integer> res = new ArrayList<>();
        for(int i=0;i<=V;i++) {
            if(inorder[i]==0) q.add(i);
        }

        while(!q.isEmpty()) {
            Integer node = q.poll();
            res.add(node);

            for(int adj:adjList.get(node)) {
                inorder[adj]--;
                if(inorder[adj]==0) q.add(adj);
            }

        }
        
        return res;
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

        BFSTopoSort obj = new BFSTopoSort();
        List<Integer> result = obj.topoSort(adjList, n);

        System.out.println("Topological Order: " + result);
    }
}

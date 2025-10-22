import java.util.ArrayList;

class Solution {
    public boolean isCyclic(int v, ArrayList<ArrayList<Integer>> adjList) {
        boolean[] vi = new boolean[v+1];
        boolean[] dfsVi = new boolean[v+1];

        for(int i=1;i<=v;i++) {
            if(!vi[i]) {
                if(dfs(i, vi, dfsVi, adjList)) return true;
            }
        }
        return false;
    }

    private boolean dfs(int idx, boolean[] vi, boolean[] dfsVi, ArrayList<ArrayList<Integer>> adjList) {
        vi[idx] = true;
        dfsVi[idx] = true;

        for(int node : adjList.get(idx)) {
            if(!vi[node]) {
                if(dfs(node, vi, dfsVi, adjList)) return true;
            } else if(dfsVi[node]) return true;
        }

        dfsVi[idx] = false;
        return false;
    }
}

public class DFSCycleDG {
    public static void main(String[] args) {
        int n = 7;
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
        for(int i = 0; i <= n; i++) adjList.add(new ArrayList<>());

        adjList.get(1).add(2);
        adjList.get(2).add(3);
        adjList.get(3).add(4);
        adjList.get(4).add(5);
        adjList.get(5).add(6);
        adjList.get(6).add(7);

        if (new Solution().isCyclic(n, adjList))
            System.out.println("1");
        else
            System.out.println("0");
    }
}

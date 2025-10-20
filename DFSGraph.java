import java.util.ArrayList;
import java.util.Arrays;

public class DFSGraph {
    public static void main(String[] args) {
        int n = 7;
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
        for(int i=0;i<=n;i++) adjList.add(new ArrayList<>());

        adjList.get(1).add(2);
        adjList.get(2).addAll(Arrays.asList(1,3,7));
        adjList.get(3).addAll(Arrays.asList(2,5));
        adjList.get(4).add(6);
        adjList.get(5).addAll(Arrays.asList(3,7));
        adjList.get(6).add(4);
        adjList.get(7).addAll(Arrays.asList(2,5));
        
        boolean[] vi = new boolean[n+1];

        for(int i=1;i<=n;i++) {
            if(!vi[i]) {
                dfs(i, adjList, vi);
            }
        }
    }

    private static void dfs(int v, ArrayList<ArrayList<Integer>> list, boolean[] vi) {
        vi[v] = true;
        System.out.println(v);

        for(int vertex: list.get(v)) {
            if(!vi[vertex]) dfs(vertex, list, vi);
        }
    }
}

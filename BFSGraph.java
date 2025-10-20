import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class BFSGraph {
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

        for(int i=0;i<=n;i++) {
            if(!vi[i]) {
                bfs(i, adjList, vi);
            }
        }
            
    }


    static void bfs(int v, ArrayList<ArrayList<Integer>> list, boolean[] vi) {

        Queue<Integer> q = new LinkedList<>();
        vi[v] = true;
        q.add(v);

        while(!q.isEmpty()) {
            int ele = q.poll();
            System.out.println(ele);
            for(int vertex: list.get(ele)) {
                if(!vi[vertex]) {
                    vi[vertex] = true;
                    q.add(vertex);
                }
            }            
        }

    }
}

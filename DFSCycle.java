import java.util.ArrayList;
import java.util.Arrays;

class Pair<T,U> {
    T first;
    U second;

    Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }
}

public class DFSCycle {
    public static void main(String[] args) {
        int n = 7;
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
        for(int i=0;i<=n;i++) adjList.add(new ArrayList<>());

        adjList.get(1).addAll(Arrays.asList(2));
        adjList.get(2).addAll(Arrays.asList(1,3));
        adjList.get(3).addAll(Arrays.asList(2,4));
        adjList.get(4).addAll(Arrays.asList(3));
        adjList.get(5).addAll(Arrays.asList(6,7));
        adjList.get(6).addAll(Arrays.asList(5,7));
        adjList.get(7).addAll(Arrays.asList(6,5));
        
        boolean[] vi = new boolean[n+1];

        for(int i=1;i<=n;i++) {
            if(!vi[i]) {
                System.out.println(checkdfscycle(i, -1, adjList, vi));
            }
        }
    }

    private static boolean checkdfscycle(int v, int par, ArrayList<ArrayList<Integer>> list, boolean[] vi) {
        vi[v] = true;
        System.out.println(v);

        for(int vertex: list.get(v)) {
            if(!vi[vertex]) {
                boolean res = checkdfscycle(vertex, v, list, vi);
                if(res) return res;
            }
            else {
                if(vertex!=par) return true;
            }
        }

        return false;
    }
}

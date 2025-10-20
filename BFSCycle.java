import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

class Pair<T,U> {
    T first;
    U second;

    Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }
}

public class BFSCycle {
    public static void main(String[] args) {
        int n = 7;
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
        for(int i=0;i<=n;i++) adjList.add(new ArrayList<>());

        adjList.get(1).addAll(Arrays.asList(2,4));
        adjList.get(2).addAll(Arrays.asList(1,3));
        adjList.get(3).addAll(Arrays.asList(2,4));
        adjList.get(4).addAll(Arrays.asList(1,3));
        adjList.get(5).addAll(Arrays.asList(6,7));
        adjList.get(6).addAll(Arrays.asList(5,7));
        adjList.get(7).addAll(Arrays.asList(6,5));
        
        boolean[] vi = new boolean[n+1];

        for(int i=1;i<=n;i++) {
            if(!vi[i]) {
                System.out.println(checkbfscycle(i, adjList, vi));
            }
        }
            
    }


    static boolean checkbfscycle(int v, ArrayList<ArrayList<Integer>> list, boolean[] vi) {
        Queue<Pair<Integer, Integer>> q = new LinkedList<>();
        vi[v] = true;
        q.add(new Pair<Integer, Integer>(v, -1));

        while(!q.isEmpty()) {
            Pair<Integer, Integer> ele = q.poll();
            for(int vertex: list.get(ele.first)) {
                if(!vi[vertex]) {
                    vi[vertex] = true;
                    q.add(new Pair<Integer, Integer>(vertex, ele.first));
                }
                else {
                    if(ele.second != vertex) return true;
                }
            }            
        }

        return false;
    }
}

class UnionFindBasic {
    int[] parent;

    UnionFindBasic(int n) {
        parent = new int[n];
        for(int i=0;i<n;i++) parent[i]=i;
    }

    int find(int x) {
        while (x!=parent[x]) {
            x = parent[x];
        }
        return x;
    }

    boolean union(int x, int y) {
        int nodeX = find(x);
        int nodeY = find(y);

        if(nodeX==nodeY) return false;
        parent[nodeX] = nodeY;

        return true;
    }
}

class UnionFindRank {
    int[] parent;
    int[] rank;

    UnionFindRank(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
    }

    int find(int x) {
        while (x!=parent[x]) {
            x = parent[x];
        }
        return x;
    }

    boolean union(int x, int y) {
        int nodeX = find(x);
        int nodeY = find(y);

        if(nodeX==nodeY) return false;
        
        if (rank[nodeX] < rank[nodeY]) {
            parent[nodeX] = nodeY;
        } else if (rank[nodeX] > rank[nodeY]) {
            parent[nodeY] = nodeX;
        } else {
            parent[nodeY] = nodeX;
            rank[nodeX]++; // increment the rank of new root
        }

        return true;
    }
}
class Solution {
    class Pair implements Comparable<Pair>{

        int n;
        int dist;
        int count;
        Pair(int n,int dist,int count){
            this.n=n;
            this.dist=dist;
            this.count=count;
        }

        public int compareTo(Pair p2){
            return this.count - p2.count;
        }

    }
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        Queue<Pair> q = new LinkedList<>();
        Map<Integer,ArrayList<ArrayList<Integer>>> adj = new HashMap<>();

        int dist[] = new int[n];

        for(int i=0;i<n;i++){
            if(i!=src)
            dist[i]=Integer.MAX_VALUE;
        }

        for(int i=0;i<n;i++){
            adj.put(i,new ArrayList<>());
        }

        for(int i=0;i<flights.length;i++){
            ArrayList<Integer> list = new ArrayList<>();
            list.add(flights[i][1]);
            list.add(flights[i][2]);
 
            adj.get(flights[i][0]).add(list);

        }


        q.add(new Pair(src,0,0));

        while(!q.isEmpty()){
            Pair curr = q.poll();
            if(curr.count>k) break;

            for(int i=0;i<adj.get(curr.n).size();i++){
                int u = curr.n;
                int v = adj.get(curr.n).get(i).get(0);
                int wt = adj.get(curr.n).get(i).get(1);

                if(dist[u]!=Integer.MAX_VALUE && curr.dist+wt<dist[v] && curr.count<=k+1){
                    dist[v] = curr.dist+wt;
                    q.add(new Pair(v,dist[v],curr.count+1));
                }
            }
        }

        if(dist[dst] == Integer.MAX_VALUE) return -1;
        return dist[dst];
    }
}

class Solution {

    static void dfs(int[][] adj,int src,boolean seen[],List<Integer> list,List<List<Integer>> ans){




        list.add(src);
        if(src == adj.length-1){
            ans.add(new ArrayList<>(list));
        list.remove(list.size()-1);
            return;
        }

        for(int i=0;i<adj[src].length;i++){

            // list.add(adj[src][i]);
            dfs(adj,adj[src][i],seen,list,ans);

        }

        list.remove(list.size()-1);

    }

    public List<List<Integer>> allPathsSourceTarget(int[][] adj) {
        boolean seen[] = new boolean[adj.length];

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        
            dfs(adj,0,seen,list,ans);
        

    return ans;
    }
}
class Solution {

    static void helper(int n,int target,int idx,int sum, List<Integer> list,List<List<Integer>> ans){
        if(list.size() == n && sum == target){
            if(!ans.contains(list))
            ans.add(new ArrayList<>(list));
        }
        if(idx>9 || sum > target) return;
        list.add(idx);
        
        helper(n,target,idx+1,sum+idx,list,ans);
        list.remove(list.size()-1);
        helper(n,target,idx+1,sum,list,ans);


    }

    public List<List<Integer>> combinationSum3(int k, int n) {
        List<Integer> list = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        boolean seen[] = new boolean[10];
        helper(k,n,1,0,list,ans);

        return ans;
    }
}
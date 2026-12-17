class Solution {

    static void helper(int nums[],int target,int sum,int idx,List<Integer> list,List<List<Integer>> ans){
        if(sum == target){
            ans.add(new ArrayList<>(list));
            return;
        }
        if(idx==nums.length || sum>target) return;

        list.add(nums[idx]);
        helper(nums,target,sum+nums[idx],idx,list,ans);
        list.remove(list.size()-1);
        helper(nums,target,sum,idx+1,list,ans);
    }

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        
        List<Integer> list = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();

        helper(nums,target,0,0,list,ans);

        return ans;

    }
}
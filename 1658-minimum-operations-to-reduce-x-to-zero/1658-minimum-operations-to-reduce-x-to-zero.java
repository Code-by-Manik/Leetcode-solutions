class Solution {
    public int minOperations(int[] nums, int x) {
        int total=0;
        for(int i:nums){
            total+=i;
        }
        int n = total-x;

        Map<Integer,Integer> map = new HashMap<>();

        map.put(0,-1);
        int sum=0;
        int len=0;
        int max=len;
        if(n==0) return nums.length;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(map.containsKey(sum-n)){
                len = i-map.get(sum-n);
            }

            if(!map.containsKey(sum)){
                map.put(sum,i);
            }

            max = Math.max(max,len);

        }
        if(max==0) return -1;
        return nums.length-max;

    }
}
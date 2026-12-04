class Solution {
    public int maxProfit(int[] arr) {
        int mini = arr[0];
        int maxP = 0;
        int profit = 0;

        for(int i:arr){
            if(i<mini) mini = i;

            profit = i - mini;

            if(maxP < profit)  maxP = profit;
        }
        return maxP;
    }
}
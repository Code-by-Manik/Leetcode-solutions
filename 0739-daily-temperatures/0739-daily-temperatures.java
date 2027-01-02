class Solution {
    class pair{
        int n;
        int idx;

        pair(int n,int idx){
            this.n=n;
            this.idx=idx;
        }
    }
    public int[] dailyTemperatures(int[] temp) {
        Stack<pair> st = new Stack<>();

        int ans[] = new int[temp.length];

        for(int i=temp.length-1;i>=0;i--){
            while(!st.isEmpty() && st.peek().n<=temp[i]){
                st.pop();
            }

            if(!st.isEmpty()){

            int diff = st.peek().idx-i;
            ans[i] = diff;
            }

            st.push(new pair(temp[i],i));
        }

        return ans;
    }
}
class Solution {

      static int searchR(int arr[],int x){

        int i=0;
        int j=arr.length-1;
        int ans = -1;
        while(i<=j){
            int mid = i + (j - i)/2;

            if(arr[mid] == x){
                ans = mid;
                i = mid+1;
            }
            else if(arr[mid]<x){
                i=mid+1;
            }
            else{
                j=mid-1;
            }


        }

        return ans;

    }

    static int searchL(int arr[],int x){

        int i=0;
        int j=arr.length-1;
        int ans = -1;
        while(i<=j){
            int mid = i + (j - i)/2;

            if(arr[mid] == x){
                ans = mid;
                j=mid-1;
            }
            else if(arr[mid]<x){
                i=mid+1;
            }
            else{
                j=mid-1;
            }


        }

        return ans;

    }

    public int[] searchRange(int[] nums, int target) {
        int l = searchL(nums,target);
        int r = searchR(nums,target);

        return new int[]{l,r};

    }
}
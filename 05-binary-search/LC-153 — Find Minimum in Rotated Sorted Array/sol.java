class Solution {
    public int findMin(int[] nums) {
        int n=nums.length;
        int l=0,r=n-1,ans=nums[0];
        if(n==1) return ans;
        while(l<=r){
            if(nums[l]<nums[r]) ans=Math.min(ans,nums[l]);
            int mid=l+(r-l)/2;
            ans=Math.min(ans,nums[mid]);
            if(nums[l]<=nums[mid]) l=mid+1;
            else r=mid-1;
        }
        return ans;
    }
}

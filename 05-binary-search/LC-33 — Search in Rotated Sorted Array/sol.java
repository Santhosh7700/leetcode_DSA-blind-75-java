class Solution {
    public int search(int[] nums, int t) {
        int n=nums.length;
        int l=0,r=n-1;
        while(l<=r){
            int mid=(l+r)/2;
            if(nums[mid]==t) return mid;
            if(nums[l]<=nums[mid]){
                if(t<nums[l]||t>nums[mid]) l=mid+1;
                else r=mid-1;
            }
            else{
                if(t<nums[mid]||t>nums[r]) r=mid-1;
                else l=mid+1;
            }
        }
        return -1;
    }
}

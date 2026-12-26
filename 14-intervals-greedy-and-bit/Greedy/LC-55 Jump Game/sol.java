class Solution {
    public boolean canJump(int[] nums) {
        int n=nums.length;
        int f=n-1;
        for(int i=n-2;i>=0;i--){
            if(nums[i]+i>=f) f=i;
        }
        if(f==0) return true;
        return false;
    }
}

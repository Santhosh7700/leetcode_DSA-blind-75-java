class Solution {
    public int maxProduct(int[] nums) {
        int min=nums[0],max=nums[0],ans=nums[0];
        for(int i=1;i<nums.length;i++){
            int x=nums[i];
            int y=nums[i]*min;
            int z=nums[i]*max;
            min=Math.min(x,Math.min(y,z));
            max=Math.max(x,Math.max(y,z));
            ans=Math.max(ans,max);
        }
        return ans;
    }
}

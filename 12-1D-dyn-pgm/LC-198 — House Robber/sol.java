class Solution {
    public int rob(int[] nums) {
        int r1=0,r2=0,max=0;
        for(int i=0;i<nums.length;i++){
            max=Math.max(r1+nums[i],r2);
            r1=r2;
            r2=max;
        }
        return max;
    }
}

class Solution {
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        int r1=0,r2=0,max1=0,max2=0;
        for(int i=0;i<nums.length-1;i++){
            max1=Math.max(r1+nums[i],r2);
            r1=r2;
            r2=max1;
        }
        r1=0;r2=0;
        for(int i=1;i<nums.length;i++){
            max2=Math.max(r1+nums[i],r2);
            r1=r2;
            r2=max2;
        }
        return Math.max(max1,max2);
    }
}

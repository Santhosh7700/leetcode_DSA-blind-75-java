class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        List<List<Integer>> l=new ArrayList<>();
        for(int i=0;i<n && nums[i]<=0;i++){
            if(i==0||nums[i]!=nums[i-1]) twosum(nums,i,l);
        }
        return l;
    }
    public void twosum(int[] nums,int i,List<List<Integer>>res){
        int l=i+1,r=nums.length-1;
        while(l<r){
            int s=nums[i]+nums[l]+nums[r];
            if(s<0) l++;
            else if(s>0) r--;
            else{
                res.add(Arrays.asList(nums[i],nums[l++],nums[r--]));
                while(l<r && nums[l]==nums[l-1]) ++l;
            }
        }
    }
}

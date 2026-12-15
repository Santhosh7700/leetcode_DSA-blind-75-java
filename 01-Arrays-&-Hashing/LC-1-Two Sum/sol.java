class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        Map<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<n;i++){
            int s=target-nums[i];
            if(!hm.containsKey(s)) hm.put(nums[i],i);
            else return new int[]{hm.get(s),i};
        }
        return new int[]{};
    }
}

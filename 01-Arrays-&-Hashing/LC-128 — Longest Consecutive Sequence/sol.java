class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        if(n==0) return 0;
        Set<Integer> hs=new HashSet<>();
        for(int i:nums) hs.add(i);
        int ls=1;
        for(int num:hs){
            if(!hs.contains(num-1)){
                int cn=num;
                int cs=1;
                while(hs.contains(cn+1)){
                    cn++;
                    cs++;
                }
                ls=Math.max(ls,cs);
            }
        }
        return ls;
    }
}

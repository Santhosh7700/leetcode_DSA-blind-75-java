class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res=new ArrayList<List<Integer>>();
        List<Integer> com=new ArrayList<>();
        backt(target,res,com,0,candidates);
        return res;
    }
    void backt(int t,List<List<Integer>> res,List<Integer> com,int st,int[] cand){
        if(t==0) res.add(new ArrayList<>(com));
        else if(t<0) return;
        for(int i=st;i<cand.length;i++){
            com.add(cand[i]);
            backt(t-cand[i],res,com,i,cand);
            com.remove(com.size()-1);
        }
    }
}

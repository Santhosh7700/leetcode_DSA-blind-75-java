class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        HashMap<Integer,List<Integer>> cg=new HashMap<>();
        for(int[] pre: prerequisites){
            if(cg.containsKey(pre[1])) cg.get(pre[1]).add(pre[0]);
            else{
                List<Integer> nc=new LinkedList<>();
                nc.add(pre[0]);
                cg.put(pre[1],nc);
            }
        }
        HashSet<Integer> vis=new HashSet<>();
        for(int i=0;i<numCourses;i++){
            if(cs(i,vis,cg)==false){
                return false;
            }
        }
        return true;
    }
    public boolean cs(int c,HashSet<Integer> vis,HashMap<Integer,List<Integer>> cg){
        if(vis.contains(c)) return false;
        if(cg.get(c)==null) return true;
        vis.add(c);
        for(int pre: cg.get(c)){
            if(cs(pre,vis,cg)==false) return false;
        }
        vis.remove(c);
        cg.put(c,null);
        return true;
    }
}

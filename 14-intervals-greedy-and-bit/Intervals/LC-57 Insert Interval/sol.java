class Solution {
    public int[][] insert(int[][] ot, int[] nt) {
        int ns=nt[0];
        int ne=nt[1];
        int l=0,r=ot.length;
        LinkedList<int[]> ll=new LinkedList<int[]>();
        while(l<r && ns>ot[l][0]){
            ll.add(ot[l]);
            l++;
        }
        int[] it=new int[2];
        if(ll.isEmpty() || ll.getLast()[1]<ns) ll.add(nt);
        else{
            it=ll.removeLast();
            it[1]=Math.max(it[1],ne);
            ll.add(it);
        }
        while(l<r){
            it=ot[l];
            l++;
            int s=it[0],e=it[1];
            if(ll.getLast()[1]<s) ll.add(it);
            else{
                it=ll.removeLast();
                it[1]=Math.max(it[1],e);
                ll.add(it);
            }
        }
        return ll.toArray(new int[ll.size()][2]);
    }
}

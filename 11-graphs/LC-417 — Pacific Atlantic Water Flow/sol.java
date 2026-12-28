class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] h) {
        if(h.length==0 || h[0].length==0) return new ArrayList<>();
        int r=h.length;
        int c=h[0].length;
        boolean[][] p=new boolean[r][c];
        boolean[][] a=new boolean[r][c];
        for(int i=0;i<r;i++){
            dfs(i,0,p,h);
            dfs(i,c-1,a,h);
        }
        for(int i=0;i<c;i++){
            dfs(0,i,p,h);
            dfs(r-1,i,a,h);
        }
        List<List<Integer>> res=new ArrayList<>();
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(p[i][j] && a[i][j]) res.add(List.of(i,j));
            }
        }
        return res;
    }
    public void dfs(int r,int c,boolean[][] rea,int[][] h){
        int[][] dir=new int[][]{{0,1},{1,0},{-1,0},{0,-1}};
        rea[r][c]=true;
        for(int[] d:dir){
            int nr=r+d[0];
            int nc=c+d[1];
            if(nr<0 || nr>=h.length || nc<0 || nc>=h[0].length) continue;
            if(rea[nr][nc]) continue;
            if(h[nr][nc]<h[r][c]) continue;
            dfs(nr,nc,rea,h);
        }
    }
}

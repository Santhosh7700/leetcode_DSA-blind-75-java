class Solution {
    public int numIslands(char[][] grid) {
        int r=grid.length;
        int c=grid[0].length;
        int il=0;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(grid[i][j]=='1'){
                    il++;
                    dfs(i,j,grid);
                }
            }
        }
        return il;
    }
    public void dfs(int r,int c,char[][] grid){
        int[][] dir=new int[][]{{0,1},{1,0},{-1,0},{0,-1}};
        if(r<0||r>=grid.length||c<0||c>=grid[0].length||grid[r][c]=='0') return;
        grid[r][c]='0';
        for(int[] d:dir){
            dfs(r+d[0],c+d[1],grid);
        }
    }
}

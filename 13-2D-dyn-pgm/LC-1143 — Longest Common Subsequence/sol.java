class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int m=text1.length();
        int n=text2.length();
        int[][] mat=new int[m+1][n+1];
        for(int j=n-1;j>=0;j--){
            for(int i=m-1;i>=0;i--){
                if(text1.charAt(i)==text2.charAt(j)) mat[i][j]=1+mat[i+1][j+1];
                else mat[i][j]=Math.max(mat[i+1][j],mat[i][j+1]);
            }
        } 
        return mat[0][0];
    }
}

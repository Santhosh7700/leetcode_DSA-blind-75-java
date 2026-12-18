class Solution {
    public int maxArea(int[] h) {
        int n=h.length;
        int l=0,r=n-1,max=0,area=0;
        while(l<r){
            int w=r-l;
            if(h[l]<h[r]){
                area=w*h[l];
                l++;
            } 
            else{
                area=w*h[r];
                r--;
            }
            max=Math.max(max,area);
        }
        return max;
    }
}

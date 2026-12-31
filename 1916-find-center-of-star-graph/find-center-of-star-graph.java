class Solution {
    public int findCenter(int[][] edges) {
        int ans=0,temp1=edges[0][0],temp2=edges[0][1];
        for(int i=0;i<2;i++){
            if(edges[1][i]==temp1)return temp1;
            else if(edges[1][i]==temp2)return temp2;
        }
        return temp2;
    }
}
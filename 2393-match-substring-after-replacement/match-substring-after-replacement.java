class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] mp = new boolean[128][128];
        for(int i=0;i<mappings.length;i++)mp[mappings[i][0]][mappings[i][1]]=true;

        int n=s.length(),m=sub.length();
        for(int i=0;i<=n-m;i++){
            int j=0;
            while(j<m){
                char a=sub.charAt(j);
                char b=s.charAt(i+j);
                if(a!=b && !mp[a][b])break;
                j++;
            }
            if(j==m)return true;
        }
        return false;
    }
}
class Solution {
    public int minimumBuckets(String s) {
        int ans=0,n=s.length();
        char[] ch= s.toCharArray();
        if(n==1){
            if(ch[0]=='H')return -1;
            return 0;
        }
        if(n==2){
            if(s.contains("H")){
                if(s.contains("."))return 1;
                return -1;
            }
            return 0;
        }
        if((ch[0]=='H' && ch[1]=='H') || (ch[n-1]=='H' && ch[n-2]=='H'))return -1;
        for(int i=0;i<n;i++){
            if(i>0 && i<n-1 && ch[i]=='H' && ch[i-1]!='.' && '.'!=ch[i+1])return -1;
            if(ch[i]=='.'){
                if(i>0 && ch[i-1]=='H'){
                    ans++;
                    if(i<n-1 && ch[i+1]=='H')ch[i+1]='%';
                }
                else if(i<n-2 && ch[i+1]=='H' && ch[i+2]=='H')ans++;
                else if(i==n-2 && ch[i+1]=='H')ans++;
            }
        }
        return ans;
    }
}
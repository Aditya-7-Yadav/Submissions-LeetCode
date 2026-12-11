class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n=s.length(),m=t.length();
        int[] l=new int[n];
        int[] r=new int[n];
        Arrays.fill(l,-1);
        Arrays.fill(r,-1);

        int i=0,j=0;
        while(i<n && j<m){
            if(s.charAt(i)==t.charAt(j)){
                l[i]=j;
                i++;
            }
            j++;
        }

        i=n-1;
        j=m-1;
        while(i>=0 && j>=0){
            if(s.charAt(i)==t.charAt(j)){
                r[i]=j;
                i--;
            }
            j--;
        }

        for(i=0;i<n;i++){
            int a=-1,b=m;

            if(i>0)a=l[i-1];
            if(i<n-1)b=r[i+1];

            if((i==0 || a!=-1) && (i==n-1 || b!=-1) && a+1<b)return true;
        }

        return false;
    }
}
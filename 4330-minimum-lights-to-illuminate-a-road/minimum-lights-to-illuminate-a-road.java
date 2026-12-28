class Solution {
    public int minLights(int[] l) {
        int ans=0, n=l.length, curr=0;
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            if(l[i]>0){
                if(curr-1<l[i])curr=l[i]+1;
            }
            if(curr>0)arr[i]=1;
            curr--;
        }
        for(int i=n-1;i>=0;i--){
            if(l[i]>0){
                if(curr-1<l[i])curr=l[i]+1;
            }
            if(curr>0)arr[i]=1;
            curr--;
            //if(arr[i]==0)ans++;
        }
        for(int i=1;i<n;i++){
            if(arr[i-1]==0){
                ans++;
                arr[i]=1;
                if(i<n-1)arr[i+1]=1;
                i++;
            }
        }
        if(arr[n-1]==0)ans++;
        return ans;
    }
}
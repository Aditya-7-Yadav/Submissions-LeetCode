class Solution {
    public int minDeletion(String s, int k) {
        int[] count= new int[26];
        int dist=0;
        for(int i=0;i<s.length();i++){
            if(count[(int)s.charAt(i)-97]==0)dist++;
           count[(int)s.charAt(i)-97]++;
        }
        Arrays.sort(count);
int ans=0;
        for(int i=0;i<26 && k<dist;i++){
            if(count[i]>0){
                ans+=count[i];
                dist--;
            }
        }

        return ans;
    }
}
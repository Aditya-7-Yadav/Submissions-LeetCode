class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] b= new int[101];
        for(int i=0;i<bulbs.size();i++){
            int n=bulbs.get(i);
            b[n]=Math.abs(1-b[n]);
        }
        List<Integer> ans= new ArrayList<>();
        for(int i=1;i<=100;i++)if(b[i]==1)ans.add(i);
        return ans;
    }
}
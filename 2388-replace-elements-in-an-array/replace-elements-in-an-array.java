class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        Map<Integer,Integer> hm= new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++)hm.put(nums[i],i);
        for(int i=0;i<op.length;i++){
            hm.put(op[i][1],hm.get(op[i][0]));
            hm.remove(op[i][0]);
        }
        for(int i:hm.keySet()){
            nums[hm.get(i)]=i;
        }
        return nums;
    }
}
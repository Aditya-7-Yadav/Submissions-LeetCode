class Solution {
    public int secondHighest(String s) {
        int n=s.length(), l=-1,sl=-1;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int d=Integer.parseInt(ch+"");
                if(d>l){
                    sl=l;
                    l=d;
                }
                else if(d>sl && d!=l)sl=d;
            }
        }
        //if(sl==l)return -1;
        return sl;
    }
}
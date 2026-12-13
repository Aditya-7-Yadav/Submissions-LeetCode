class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        for(int i=0;i<s.length();i++){
            if(i%2==1){
                sb.setCharAt(i,(char)(s.charAt(i-1)+Integer.parseInt(s.substring(i,i+1))));
            }
        }
        return sb.toString();
    }
}
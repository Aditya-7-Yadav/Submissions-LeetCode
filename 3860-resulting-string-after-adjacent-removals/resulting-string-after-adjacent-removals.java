class Solution {
    public String resultingString(String s) {
        Stack<Character> st= new Stack<>();
        int i=1,n=s.length();
        st.push(s.charAt(0));
        while(i<n){
            char ch=s.charAt(i);
            if(!st.isEmpty() && (Math.abs(st.peek()-ch)==1 || Math.abs(st.peek()-ch)==25))st.pop();
            else st.push(ch);
            i++;
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}
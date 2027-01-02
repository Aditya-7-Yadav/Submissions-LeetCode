class Solution {
    public String removeDigit(String numb, char di) {
        char[] ch= numb.toCharArray();
        int n=ch.length, d=di-'0',occ=0;
        for(int i=0;i<n;i++){
            int cn=ch[i]-'0';
            if(cn==d ){
                occ++;
                
                if( i<n-1 && ch[i+1]-'0'>cn ){
                    StringBuilder sb = new StringBuilder();
                    for(int j=0;j<ch.length;j++){
                        if(j!=i)sb.append(ch[j]);
                    }
                    return sb.toString();
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int j=0;j<n;j++){
            if(ch[j]-'0'==d){
                occ--;
            if(occ==0)continue;
            }
            sb.append(ch[j]);
        }
return sb.toString();

    }
}
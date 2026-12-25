class Solution {
    public int flipLights(int n, int presses) {
        n=Math.min(n,6);
        Set<String> hs=new HashSet<>();
        Queue<String> q=new LinkedList<>();
        String s="1".repeat(n);
        q.add(s);
        hs.add(s);

        for(int k=0;k<presses;k++){
            int size=q.size();
            Set<String> temp=new HashSet<>();

            while(size-->0){
                String str=q.poll();

                for(int b=0;b<4;b++){
                    char[] arr=str.toCharArray();

                    for(int i=0;i<n;i++){
                        if(b==0)arr[i]=arr[i]=='1'?'0':'1';
                        else if(b==1 && (i+1)%2==0)arr[i]=arr[i]=='1'?'0':'1';
                        else if(b==2 && (i+1)%2==1)arr[i]=arr[i]=='1'?'0':'1';
                        else if(b==3 && i%3==0)arr[i]=arr[i]=='1'?'0':'1';
                    }

                    String ns=new String(arr);
                    if(!temp.contains(ns)){
                        temp.add(ns);
                        q.add(ns);
                    }
                }
            }

            hs=temp;
        }

        return hs.size();
    }
}
class Cashier {
    HashMap<Integer,Integer> hm=new HashMap<>();
    int n,discount,cnt=0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        for(int i=0;i<products.length;i++)hm.put(products[i],prices[i]);
    }

    public double getBill(int[] product, int[] amount) {
        cnt++;
        double ans=0;
        for(int i=0;i<product.length;i++)ans+=hm.get(product[i])*amount[i];
        if(cnt%n==0)ans=ans*(100-discount)/100.0;
        return ans;
    }
}
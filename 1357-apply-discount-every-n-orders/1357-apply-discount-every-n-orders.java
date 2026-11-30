class Cashier {
    double bill=0;
    int n;
    int discount;
    int customer_num=0;
    Map<Integer,Integer> map=new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        for(int i=0;i<products.length;i++){

            int price=prices[i];
            int id=products[i];
            map.put(id,price);
        }
    }

    public double getBill(int[] product, int[] amount) {
        double bill=0;
        customer_num++;
        for(int i=0;i<product.length;i++){
            int id=product[i];
            int count=amount[i];
            bill+=map.get(id)*count;
            
        }
        if(customer_num==n){
            customer_num=0;
            bill=bill*((100-discount)/100.0);
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
//Approach Normal Simulation O(n)
class Cashier {
    int n;
    Map<Integer,Integer> map;
    int discount;
    int count;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.map=new HashMap<>();
        this.discount=discount;
        count=0;

        for(int i=0;i<products.length;i++){
            map.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;

        if(count%n!=0){
            double current=0;

            for(int i=0;i<product.length;i++){
                int price=map.get(product[i]);

                current+=amount[i]*price;
            }

            return current;
        }else{
            double current=0;

            for(int i=0;i<product.length;i++){
                int price=map.get(product[i]);

                current+=amount[i]*price;
            }

            current=current*(100.0-discount)/100;

            return current;
        }
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */

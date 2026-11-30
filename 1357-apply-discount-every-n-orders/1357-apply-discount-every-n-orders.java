class Cashier {
    private int n;
    private int discount;
    private int[] products;
    private int[] prices;
    private int count;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
        count = 0;
    }
    
    public double getBill(int[] product, int[] amount) {
        double pay = 0;
        count++;
        for(int i = 0; i < product.length; i++) {
            for(int j = 0; j < products.length; j++) {
                if(product[i] == products[j]) {
                    pay += amount[i] * prices[j];
                    break;
                }
            }
        }
        if(count % n == 0) {
            pay = pay * (100.0 - discount) / 100;
        }
        return pay;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
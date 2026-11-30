class Cashier {
    private int mod;
    private int orderNumber;
    private double discount;
    private Map<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        mod = n;
        this.discount = (100d - discount) / 100;
        priceMap = new HashMap();
        
        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        orderNumber = (orderNumber + 1) % mod;

        double dis = 1.0d;
        if (orderNumber == 0) {
            dis = this.discount;
        }

        double total = 0;

        for (int i = 0; i < product.length; i++) {
            total += priceMap.get(product[i]) * amount[i] * dis;
        }

        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
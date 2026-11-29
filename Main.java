class Main{
    public static void main(String[] args){
        System.out.println("hey ranjan");

        ShoppingCart sc= new ShoppingCart(new FlatDiscount(20));

        Product product = new Product((float)100);
        System.out.println(sc.discountedPrice(product));

        ShoppingCart sc2= new ShoppingCart(new PercentageDiscount  (20));

        Product product2 = new Product((float)200);
        System.out.println(sc2.discountedPrice(product2));
    }
}
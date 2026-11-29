class Main{
    public static void main(String[] args){
        System.out.println("hey ranjan");

        ShoppingCart sc= new ShoppingCart(new FlatDiscount());

        Product product = new Product((float)100);
        System.out.println(sc.discountedPrice(new DiscountRequest(product.price, 10) ));

        ShoppingCart sc2= new ShoppingCart(new PercentageDiscount  ());

        Product product2 = new Product((float)200);
        System.out.println(sc2.discountedPrice(new DiscountRequest(product2.price,10)));

        ShoppingCart sc3= new ShoppingCart(new NoDiscount  ());

        Product product3 = new Product((float)2000);
        System.out.println(sc3.discountedPrice(new DiscountRequest(product3.price,0)));
    }
}
public class Main {

    public static void main(String[] args) {

        Product product = new Product(2000);

        ShoppingCart cart =
            new ShoppingCart(new NoDiscount());

        System.out.println(cart.discountedPrice(product));

        cart.setDiscountStrategy(
            new PercentageDiscount(20)
        );

        System.out.println(cart.discountedPrice(product));

        cart.setDiscountStrategy(
            new FlatDiscount(300)
        );

        System.out.println(cart.discountedPrice(product));
    }
}
import product.Product;
import shoppingcart.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        Product apple = new Product("Apple", 1.2, "Fruits");
        Product banana = new Product("Banana", 0.8, "Fruits");
        Product appleCopy = new Product("Apple", 1.2, "Fruits");
        Product orange = new Product("Orange", 1.0, "Fruits");
        Product teapot = new Product("Teapot", 2000);

        System.out.println("Is apple more expensive than banana? " + apple.isMoreExpensiveThan(banana));

        System.out.println("Is apple equal to appleCopy? " + apple.equals(appleCopy));
        System.out.println("Is apple equal to orange? " + apple.equals(orange));

        apple.applyDiscount();
        System.out.println("Apple price after default discount: " + apple);
        apple.applyDiscountFixed(1);
        System.out.println("Apple price after fixed discount: " + apple);
        apple.applyDiscountPercentages(2);
        System.out.println("Apple price after percentages discount: " + apple);


        ShoppingCart cart = new ShoppingCart();

        cart.addProduct(apple);
        cart.addProduct(banana);
        cart.addProduct(teapot);
        System.out.println("Cart after adding products: " + cart);

        cart.removeProduct(apple);
        System.out.println("Cart after removing apple: " + cart);

        Product[] productsToAdd = {apple, orange};
        cart.addProduct(productsToAdd);
        System.out.println("Cart after adding array of products: " + cart);

        ShoppingCart cart2 = new ShoppingCart();
        cart2.addProduct(banana);
        cart2.addProduct(orange);
        ShoppingCart cart3 = new ShoppingCart();
        cart3.addProduct(banana);
        cart3.addProduct(orange);

        System.out.println("Is cart2 equal to cart3? " + cart2.equals(cart3));

        System.out.println("Cart toString: " + cart);
        System.out.println("Cart totalPrice: " + cart.calculateTotal());
    }
}

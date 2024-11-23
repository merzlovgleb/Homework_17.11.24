package shoppingcart;

import product.Product;

public class ShoppingCart {
    private Product[] products;
    private int capacity;

    public ShoppingCart() {
        products = new Product[10];
        capacity = 0;
    }

    public void addProduct(Product product) {
        if (capacity == products.length) {
            resizeArray();
        }
        products[capacity] = product;
        capacity++;
    }

    public void removeProduct(Product product) {
        if (capacity == 0) throw new RuntimeException("Cannot delete product from an empty shopping cart");
        for (int i = 0; i < capacity; i++) {
            if (products[i].equals(product)) {
                products[i] = null;
                compactCart();
                capacity--;
            }
        }
    }

    public void addProduct(Product[] productList) {
        while (capacity + productList.length >= products.length) {
            resizeArray();
        }
        for (Product product : productList) {
            products[capacity] = product;
            capacity++;
        }
    }

    @Override
    public boolean equals(Object other) {
        if (other == null) return false;
        if (other == this) return true;
        if (!(other instanceof ShoppingCart)) return false;

        ShoppingCart otherCart = (ShoppingCart) other;
        if (this.capacity != otherCart.capacity) return false;
        for (int i = 0; i < capacity; i++) {
            if (!(this.products[i].equals(otherCart.products[i]))) return false;
        }
        return true;
    }

    public double calculateTotal() {
        double totalPrice = 0;
        for (int i = 0; i < capacity; i++) {
            totalPrice += products[i].getPrice();
        }
        return totalPrice;
    }

    @Override
    public String toString() {
        if (capacity == 0) return "Cart is empty";
        StringBuilder stringCart = new StringBuilder();
        for (int i = 0; i < capacity; i++) {
            stringCart.append(products[i].toString());
            if (i < capacity - 1) stringCart.append(" ,");
        }
        return stringCart.toString();
    }

    private void resizeArray() {
        Product[] newProducts = new Product[products.length * 2];
        for (int i = 0; i < products.length; i++) {
            newProducts[i] = products[i];
        }
        products = newProducts;
    }

    private void compactCart() {
        int nullIndex = -1;
        for (int i = 0; i < products.length; i++) {
            if (products[i] == null) {
                nullIndex = i;
                break;
            }
        }

        for (int i = nullIndex; i < products.length - 1; i++) {
            products[i] = products[i + 1];
        }
        products[products.length - 1] = null;
    }
}


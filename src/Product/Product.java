package Product;

public class Product {
        private String name;
        private double price;
        private String category;

        public Product(String name, double price, String category) {
            this.name = name;
            this.price = price;
            this.category = category;
        }

        public Product(String name, double price) {
            this.name = name;
            this.price = price;
            category = "Uncategorized";
        }

        @Override
        public String toString() {
            return String.format("product.Product {name='%s', price=%f, category='%s'}", name, price, category);
        }

        @Override
        public boolean equals(Object other) {
            if (other == null) return false;
            if (other == this) return true;
            if (!(other instanceof Product)) return false;
            Product otherProduct = (Product) other;

            return this.name.equals(otherProduct.name) &&  this.price == otherProduct.price;
        }

        public void applyDiscountPercentages(double discountPercentage) {
            if (discountPercentage > 100) throw new ArithmeticException("Discount cannot be greater than 100%");
            this.price *= (100 - discountPercentage) / 100;
        }

        public void applyDiscountFixed(double discountSize) {
            if (discountSize > price) throw new ArithmeticException("Discount cannot be greater than product price");
            this.price -= discountSize;
        }

        public void applyDiscount() {
            this.price *= 0.95;
        }

        public boolean isMoreExpensiveThan(Product other) {
            return this.price > other.price;
        }

        public double getPrice() {
            return this.price;
        }
    }


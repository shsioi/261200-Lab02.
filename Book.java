//680610797 Sutinnawat Jantaraworachet
public class Book {
    String title;
    String author;
    double price;
    double discountPercentage;

    public Book() {
        this("Unknown title", "Unknown author", 0.0, 0.0 );
    }

    public Book(String title, String author, double price,double discountPercentage) {
        this.title = title;
        this.author = author;
        if (price > 0)
            this.price = price;
        if (discountPercentage > 0.00 && discountPercentage < 100.00) {
            this.discountPercentage = discountPercentage;
        }
    }

    public void updatePrice ( double newPrice){
        if (newPrice > 0) {
            this.price = newPrice;
        }else {
            System.out.println("Error: Price must be greater than 0.00");
        }
    }

    public void applyDiscount(double discountPercentage) {
        if (discountPercentage <= 0.00 || discountPercentage >= 100.00) {
            System.out.printf("Error: Invalid discount percentage (%.2f%%). Must be greater than 0.00 and less than 100.00.%n", discountPercentage);
            return;
        }
        this.discountPercentage = discountPercentage;
        this.price = this.price * (1.0 - (discountPercentage / 100.0));
        System.out.printf("Applied %.2f%% discount. New price: %.2f%n", discountPercentage, this.price);
    }



    public String getDetails() {
        return "Title: " + this.title + "\n"
                + "Author: " + this.author + "\n"
                + "Price: " + this.price +"\n"
                + "Discount: " + String.format(" %.2f%%", this.discountPercentage);
        // TODO: Complete the rest of this method.
    }
}
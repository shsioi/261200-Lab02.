import javax.swing.*;

public class Main{
    public static void main(String[] args) {
//        Book moo = new Book("MOO",
//                "MooMoo",
//                1974.00);
//        System.out.println(moo.getDetails());
//        moo.updatePrice(-199000);
//        System.out.println(moo.getDetails());

        Book blank = new Book();
        System.out.println(blank.getDetails());

        Book unknownBook = new Book();
        System.out.println(unknownBook.getDetails());

        Book hp1Book = new Book("Harry Potter and the Philosopher\'s Stone", "J.K. Rowling", 350.00,20.00);
        System.out.println(hp1Book.getDetails());
        hp1Book.updatePrice(32000.00);
        hp1Book.applyDiscount(20);
        System.out.println(hp1Book.getDetails());
    }
}
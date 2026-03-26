package Proxy;

import Base.Book;
import Base.BookInterface;
import Base.User;

public class premiumBookProxy implements BookInterface {
    private final Book book;

    public premiumBookProxy(Book book) {
        this.book = book;
    }
    public void returnBook() {
        book.returnBook();
    }
    public void borrowBook(User user) {
        book.borrowBook(user);
        System.out.println("Premium book with +10 days allowed");
    }

}

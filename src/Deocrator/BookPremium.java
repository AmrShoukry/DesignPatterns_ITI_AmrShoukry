// 3

package Deocrator;

import Base.BookInterface;
import Base.User;

public class BookPremium extends BookDecorator {
    public BookPremium(BookInterface bookDecorated) {
        super(bookDecorated);
    }

    @Override
    public void borrowBook(User user) {
        super.borrowBook(user);
        System.out.println("Premium Book with +10 days allowed");
    }

}

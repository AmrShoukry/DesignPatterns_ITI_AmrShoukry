// 3

package Deocrator;

import Base.BookInterface;
import Base.User;

abstract public class BookDecorator implements BookInterface {
    BookInterface bookDecorated;

    public BookDecorator(BookInterface bookDecorated) {
        this.bookDecorated = bookDecorated;
    }

    @Override
    public void borrowBook(User user) {
        bookDecorated.borrowBook(user);
    }

    @Override
    public void returnBook() {
        bookDecorated.returnBook();
    }
}

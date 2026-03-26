// 5

package ChainOfResponsibility;

import Base.Book;
import Base.User;
import Singleton.LibraryService;

public class Librarian extends Approver {
    @Override
    public void processRequest(User user, Book book, int requestDays) {
        if (requestDays <= 7) {
            System.out.println("Librarian approved '" + book.getTitle());

            // 6
            LibraryService.getInstance().borrowBook(book.getTitle(), user);
        } else if (nextApprover != null) {
            nextApprover.processRequest(user, book, requestDays);
        }
    }
}
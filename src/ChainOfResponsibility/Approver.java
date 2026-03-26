// 5

package ChainOfResponsibility;

import Base.Book;
import Base.User;

public abstract class Approver {
    protected Approver nextApprover;

    public void setNext(Approver nextApprover) {
        this.nextApprover = nextApprover;
    }

    public abstract void processRequest(User user, Book book, int requestDays);
}
// 5

package Facade;

import Base.Book;
import Base.User;
import ChainOfResponsibility.Approver;
import ChainOfResponsibility.Director;
import ChainOfResponsibility.Librarian;
import ChainOfResponsibility.Manager;

public class RolesFacade {
    Approver nextApprover;

    public RolesFacade() {
        Approver librarian = new Librarian();
        Approver manager = new Manager();
        Approver director = new Director();

        librarian.setNext(manager);
        manager.setNext(director);

        this.nextApprover = librarian;
    }

    public void processRequest(User user, Book book, int requestDays) {
        nextApprover.processRequest(user, book, requestDays);
    }

}

import Adapter.JSONAdapter;
import Adapter.JSONInterface;
import Base.Book;
import Base.BookInterface;
import Base.BookType;
import Base.User;
import Deocrator.BookPremium;
import Facade.RolesFacade;
import Factory.BookFactory;
import Proxy.premiumBookProxy;
import Singleton.LibraryService;

public class Main {
    public static void main(String[] args) {

        // 1
        LibraryService AlexLibrary = LibraryService.getInstance();

        // 2
        Book book1 = BookFactory.createBook(BookType.EBOOK, "Amr's ebook", "Amr Shoukry", 2026);
        Book book2 = BookFactory.createBook(BookType.HISTORICAL, "Amr's history", "Amr Shoukry", 2026);
        Book book3 = BookFactory.createBook(BookType.PHYSICAL, "Amr's physics", "Amr Shoukry", 2026);
        AlexLibrary.addBook(book1);
        AlexLibrary.addBook(book2);
        AlexLibrary.addBook(book3);

        // 3
        BookInterface premiumHistoricalBook = new BookPremium(book2);

        // 4
        BookInterface ebook = new premiumBookProxy(book1);

        // 5, 6, 9
        User user = new User("Amr", true);
        RolesFacade rolesFacade = new RolesFacade();
        rolesFacade.processRequest(user, book1, 7);

        // 7
        String bookJson = "{"
                + "\"bookTitle\": \"Amr Book\","
                + "\"authorName\": \"Amr Shoukry\","
                + "\"year\": 2026,"
                + "\"isBorrowable\": true"
                + "}";

        JSONInterface adapter = new JSONAdapter(bookJson);
        Book fromJSONBook = adapter.fromJSON();

        // 8
        fromJSONBook.subscribe(user);
        fromJSONBook.returnBook();
    }
}

// 2

package Factory;

import Base.*;

public class BookFactory {
    public static Book createBook(BookType type, String title, String author, int year) {
        return switch (type) {
            case PHYSICAL -> new PhysicalBook(title, author, year);
            case EBOOK -> new EBook(title, author, year);
            case HISTORICAL -> new HistoricalBook(title, author, year);
        };
    }
}

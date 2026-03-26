// 7

package Adapter;

import Base.Book;
import Base.BookInterface;

public class JSONAdapter implements JSONInterface {
    String json;
    public JSONAdapter(String json) {
        this.json = json;
    }

    public Book fromJSON() {
        String title = json.split("\"bookTitle\": \"")[1].split("\"")[0];
        String author = json.split("\"authorName\": \"")[1].split("\"")[0];
        int year = Integer.parseInt(json.split("\"year\": ")[1].split(",")[0]);
        boolean borrowable = Boolean.parseBoolean(
                json.split("\"isBorrowable\": ")[1].replace("}", "").trim()
        );

        Book book = new Book(title, author, year);
        book.setAvailable(borrowable);

        return book;
    }

}

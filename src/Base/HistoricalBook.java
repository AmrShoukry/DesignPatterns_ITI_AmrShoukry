package Base;

public class HistoricalBook extends Book {
    public HistoricalBook(String title, String authorName, int year) {
        super(title, authorName, year);
    }
    @Override
    public void borrowBook(User user) {
        System.out.println("Historical Base.Book: "+super.getTitle() + " has been borrowed by " + user.getName() + ".");

    }
 }

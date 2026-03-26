package Base;

public class PhysicalBook extends Book {

    public PhysicalBook(String title, String authorName, int year) {
        super(title, authorName, year);
    }

    @Override
    public void borrowBook(User user) {
        System.out.println("Physical Base.Book: "+super.getTitle() + " has been borrowed by " + user.getName() + ".");

    }
}

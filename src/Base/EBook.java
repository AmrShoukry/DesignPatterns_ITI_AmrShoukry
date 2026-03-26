package Base;

public class EBook extends Book{

    public EBook(String title, String authorName, int year) {
        super(title, authorName, year);
    }

    @Override
    public void borrowBook(User user) {
        System.out.println( user.getName()+" borrowed the e-book: "+super.getTitle() );
    }
}

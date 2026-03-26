package Base;

import Observer.Observer;
import Observer.Subject;

import java.util.ArrayList;
import java.util.List;

public class Book implements BookInterface, Subject {
    private final String title;

    // 7
    private final String authorName;
    private final int year;
    private boolean isAvailable;

    // 8
    private final List<Observer> observers;


    public Book(String title, String authorName, int year) {
        this.title = title;
        this.authorName = authorName;
        this.year = year;
        this.isAvailable = true;
        this.observers = new ArrayList<>();
    }

    public boolean isAvailable() {
        return isAvailable;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthorName() {return authorName;}
    public int getYear() {return year;}
    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
    public void borrowBook(User user) {
        if (isAvailable) {
            isAvailable = false;
            System.out.println(user.getName()+" "+title + " has been borrowed.");
        } else {
            System.out.println(title + " is not available.");
        }
    }

    public void returnBook() {
        isAvailable = true;
        System.out.println(title + " has been returned.");
    }

    // 8

    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update("Book " + title + "is available");
        }
    }



}

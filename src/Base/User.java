// 8

package Base;

import Observer.Observer;

public class User implements Observer {
    private String name;
    private boolean isPremium;
    public User(String name) {
        this.name = name;
    }

    public User( String name,boolean isPremium) {
        this.isPremium = isPremium;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isPremium() {
        return isPremium;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPremium(boolean premium) {
        isPremium = premium;
    }

    public void update(String description) {
        System.out.println("Coming notification: " + description);
    }


}

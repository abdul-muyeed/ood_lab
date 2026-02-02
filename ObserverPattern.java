import java.util.ArrayList;
import java.util.List;

public class ObserverPattern {
    public static void main(String[] args) {
        YoutubeChannel youtubeChannel = new YoutubeChannel();
        Observer b = new BinaryObserver();
        Observer h = new HexObserver();
        youtubeChannel.add(b);
        youtubeChannel.add(h);
        youtubeChannel.setNumber(10);
        youtubeChannel.remove(h);
        youtubeChannel.setNumber(10);
        
    }
}

interface Subject {
    void notifyAllObserver();
    void add(Observer observer);
    void remove(Observer observer);
}
interface Observer {
    void update(int number);
}

class YoutubeChannel implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private int state;

    public void setNumber(int state){
        this.state = state;
        notifyAllObserver();
    }
    public void add(Observer observer){
        observers.add(observer);
    }
    public void remove(Observer observer){
        observers.remove(observer);
    }
    public void notifyAllObserver(){
        for(Observer observer:observers){
            observer.update(state);
        }
    }   

}
class BinaryObserver implements Observer {
    private String name = "Binary Observer";

    public String getName() {
        return name;
    }
    public void update(int number){
        System.out.println(name +": " + Integer.toBinaryString(number));
    }
    
}

class HexObserver implements Observer {
    private String name = "Hex Observer";

    public String getName() {
        return name;
    }
    public void update(int number){
        System.out.println(name +": " + Integer.toHexString(number).toUpperCase());
    }
    
}

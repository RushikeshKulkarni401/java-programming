import java.util.ArrayList;
import java.util.List;

interface Observer {
    void update(String news);
}

class NewsChannel implements Observer {
    private String name;
    public NewsChannel(String name) {
        this.name = name;
    }
    @Override
    public void update(String news) {
        System.out.println(name + " received news update: " + news);
    }
}

class RadioChannel implements Observer {
    private String name;
    public RadioChannel(String name) {
        this.name = name;
    }
    @Override
    public void update(String news) {
        System.out.println(name + " received news update: " + news);
    }
}

class BloombergConnection {
    private List<Observer> observers = new ArrayList<>();
    private String news;
    public void addObserver(Observer observer) {
        observers.add(observer);
    }
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }
    public void setNews(String news) {
        this.news = news;
        notifyAllObservers();
    }
    private void notifyAllObservers() {
        for (Observer observer : observers) {
            observer.update(news);
        }
    }
}


public class ObserverExample {
    public static void main(String[] args) {
        BloombergConnection bloomberg = new BloombergConnection();
        NewsChannel cnn = new NewsChannel("CNN");
        NewsChannel bbc = new NewsChannel("BBC");
        RadioChannel npr = new RadioChannel("NPR");

        bloomberg.addObserver(cnn);
        bloomberg.addObserver(bbc);
        bloomberg.addObserver(npr);

        bloomberg.setNews("Breaking News: Observer Pattern in Action!");
    }
}
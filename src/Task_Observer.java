import java.util.ArrayList;
import java.util.List;

interface IObserver {
    void update(double price);
}

interface ISubject {
    void registerObserver(IObserver observer);
    void removeObserver(IObserver observer);
    void notifyObservers();
}


class CurrencyExchange implements ISubject {
    private List<IObserver> observers = new ArrayList<>();
    private double price;

    public void setPrice(double price) {
        this.price = price;
        notifyObservers();
    }

    @Override
    public void registerObserver(IObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (IObserver observer : observers) {
            observer.update(price);
        }
    }
}


class BankClient implements IObserver {
    @Override
    public void update(double price) {
        System.out.println(price);
    }
}

class Investor implements IObserver {
    @Override
    public void update(double price) {
        if (price < 90) {
            System.out.println(price);
        } else {
            System.out.println(price);
        }
    }
}

class NewsAgency implements IObserver {
    @Override
    public void update(double price) {
        System.out.println(price);
    }
}

public class Task_Observer {
    public static void main(String[] args) {
        CurrencyExchange exchange = new CurrencyExchange();

        IObserver bank = new BankClient();
        IObserver investor = new Investor();
        IObserver news = new NewsAgency();

        exchange.registerObserver(bank);
        exchange.registerObserver(investor);
        exchange.registerObserver(news);

        exchange.setPrice(85.5);

        exchange.setPrice(95.0);

        exchange.removeObserver(bank);
        
        exchange.setPrice(92.0);
    }
}

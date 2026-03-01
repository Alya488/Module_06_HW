import java.util.Scanner;

interface IPaymentStrategy {
    void pay(int amount);
}


class CreditCardPayment implements IPaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println(amount);
    }
}
class PayPalPayment implements IPaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println(amount);
    }
}
class CryptoPayment implements IPaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println(amount);
    }
}


class PaymentContext {
    private IPaymentStrategy strategy;

    public void setStrategy(IPaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void executePayment(int amount) {
        if (strategy == null) {
            System.out.println("error");
            return;
        }
        strategy.pay(amount);
    }
}


public class Task_Strategy {
    public static void main(String[] args) {
        PaymentContext context = new PaymentContext();
        Scanner scanner = new Scanner(System.in);

        System.out.println("1 - Card, 2 - PayPal, 3 - Crypto");
        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            context.setStrategy(new CreditCardPayment());
        } else if (choice.equals("2")) {
            context.setStrategy(new PayPalPayment());
        } else if (choice.equals("3")) {
            context.setStrategy(new CryptoPayment());
        }

        context.executePayment(1000);

        scanner.close();
    }
}


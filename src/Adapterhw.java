interface IPaymentProcessor {
    void processPayment(double amount);
}

class PayPalPaymentProcessor implements IPaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("Payment через PayPal: " + amount);
    }
}

class StripePaymentService {
    public void makeTransaction(double totalAmount) {
        System.out.println("Stripe transaction: " + totalAmount);
    }
}

class StripePaymentAdapter implements IPaymentProcessor {
    private StripePaymentService stripe;

    public StripePaymentAdapter(StripePaymentService stripe) {
        this.stripe = stripe;
    }

    public void processPayment(double amount) {
        stripe.makeTransaction(amount);
    }
}

class KaspiPaymentService {
    public void pay(double money) {
        System.out.println("Kaspi payment: " + money);
    }
}

class KaspiPaymentAdapter implements IPaymentProcessor {
    private KaspiPaymentService kaspi;

    public KaspiPaymentAdapter(KaspiPaymentService kaspi) {
        this.kaspi = kaspi;
    }

    public void processPayment(double amount) {
        kaspi.pay(amount);
    }
}

public class Adapterhw {
    public static void main(String[] args) {

        IPaymentProcessor paypal = new PayPalPaymentProcessor();
        paypal.processPayment(10000);

        StripePaymentService stripeService = new StripePaymentService();
        IPaymentProcessor stripe = new StripePaymentAdapter(stripeService);
        stripe.processPayment(12000);

        KaspiPaymentService kaspiService = new KaspiPaymentService();
        IPaymentProcessor kaspi = new KaspiPaymentAdapter(kaspiService);
        kaspi.processPayment(13000);
    }
}
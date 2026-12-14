import java.util.ArrayList;

class PaymentMethodTest {

    public static void main(String[] args) {
        PaymentMethod paymentMethod = new PaymentMethod();
        paymentMethod.setHolder("Jana");
        CreditCard creditCard = new CreditCard();
        creditCard.setHolder("Jana");
        PayPal payPal = new PayPal();
        payPal.setHolder("Florian");
        GooglePay googlePay = new GooglePay();
        googlePay.setHolder("Alice");

        // General implementation of the superclass
        paymentMethod.processPayment(100.0);    // prints Jana paid 100.0 EUR.
        paymentMethod.refundPayment(50.0);      // prints Jana received a refund of 50.0 EUR.

        ArrayList<PaymentMethod> paymentMethods = new ArrayList<>();
        paymentMethods.add(creditCard);
        paymentMethods.add(payPal);
        paymentMethods.add(googlePay);

        // Declared type is PaymentMethod, but the actual type of the object decides which method runs
        for (PaymentMethod method : paymentMethods) {
            System.out.println(method.getHolder());     // uniform access to the holder via the superclass
            method.processPayment(100.0);
            method.refundPayment(50.0);
        }
        // prints Jana
        // prints Jana paid 100.0 EUR by credit card.
        // prints Jana received a refund of 50.0 EUR by credit card.
        // prints Florian
        // prints Florian paid 100.0 EUR using PayPal.
        // prints Florian received a refund of 50.0 EUR via PayPal.
        // prints Alice
        // prints Alice paid 100.0 EUR using Google Pay.
        // prints Alice received a refund of 50.0 EUR via Google Pay.

        // Thought experiment: every subclass instance is a PaymentMethod, so all three can be passed
        pay(creditCard, 25.0);      // prints Jana paid 25.0 EUR by credit card.
        pay(payPal, 25.0);          // prints Florian paid 25.0 EUR using PayPal.
        pay(googlePay, 25.0);       // prints Alice paid 25.0 EUR using Google Pay.
    }

    public static void pay(PaymentMethod method, double amount) {
        method.processPayment(amount);
    }
}

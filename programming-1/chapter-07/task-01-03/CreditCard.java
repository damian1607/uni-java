class CreditCard extends PaymentMethod {

    @Override
    public void processPayment(double amount) {
        // holder directly would not compile because it is private in PaymentMethod
        System.out.println(getHolder() + " paid " + amount + " EUR by credit card.");
    }

    @Override
    public void refundPayment(double amount) {
        System.out.println(getHolder() + " received a refund of " + amount + " EUR by credit card.");
    }
}

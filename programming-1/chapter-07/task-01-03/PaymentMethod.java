class PaymentMethod {

    private String holder;

    public String getHolder() {
        return this.holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public void processPayment(double amount) {
        System.out.println(holder + " paid " + amount + " EUR.");
    }

    public void refundPayment(double amount) {
        System.out.println(holder + " received a refund of " + amount + " EUR.");
    }
}


public class MoMoWallet {

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException("Wrong phone number");
        }

        if (pin == null || !pin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("Wrong PIN");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        balance = 0;
        withdrawnToday = 0;
        transactionCount = 0;
    }

    public boolean deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;
            transactionCount++;
            return true;
        } else {
            return false;
        }
    }

    public boolean withdraw(double amount, String pin) {

        if (!this.pin.equals(pin)) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        transactionCount++;

        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {

        if (to == null) {
            return false;
        }

        if (to == this) {
            return false;
        }

        if (withdraw(amount, pin)) {
            to.deposit(amount);
            return true;
        } else {
            return false;
        }
    }

    public boolean changePin(String oldPin, String newPin) {

        if (!this.pin.equals(oldPin)) {
            return false;
        }

        if (newPin == null || !newPin.matches("[0-9]{4}")) {
            return false;
        }

        pin = newPin;

        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {

        String maskedPhone = phoneNumber.substring(0, 3)
                + "****" + phoneNumber.substring(7);

        return maskedPhone;
    }

    @Override
    public String toString() {

        return String.format("%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }
}
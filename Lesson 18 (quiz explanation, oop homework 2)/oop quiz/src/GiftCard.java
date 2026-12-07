public class GiftCard {
    private int balance;
    private boolean locked;

    public GiftCard(int balance) {
        this.balance = Math.max(balance, 0);
    }

    public int getBalance() {
        return balance;
    }

    public void lock() {
        locked = true;
    }

    public void unlock() {
        locked = false;
    }

    public boolean transferTo(GiftCard recipient, int amount) {
        if (recipient == null || recipient == this || locked || recipient.locked) {
            return false;
        }
        if (amount < 1 || amount > 100 || amount > balance) {
            return false;
        }

        balance -= amount;
        recipient.balance += amount;
        return true;
    }

    @Override
    public String toString() {
        return "GiftCard{" +
                "balance=" + balance +
                ", locked=" + locked +
                '}';
    }
}

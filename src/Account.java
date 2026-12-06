public class Account {

    private String id;
    private String name;
    private int balance;

    public Account(String id, String name) {
        this.id = id;
        this.name = name;
        this.balance = 0;
    }

    public Account(String id, String name, int balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public int credit(int amount) {
        if (amount > 0) {
            int newBalance = balance + amount;
            this.balance = newBalance;
            return newBalance;
        } else {
            System.out.println("Invalid amount");
            return balance;
        }
    }

    public int debit(int amount) {
        if (amount > 0 && amount < balance) {
            int newBalance = balance - amount;
            this.balance = newBalance;
            return newBalance;
        } else {
            System.out.println("Invalid amount or insufficient funds");
            return balance;
        }
    }

    public int transferTo(Account another, int amount) {
        if (amount > 0 && amount < balance) {
            int newBalance = debit(amount);
            another.credit(amount);
            return newBalance;
        } else {
            System.out.println("Invalid amount or insufficient funds");
            return balance;
        }
    }

    @Override
    public String toString() {
        return "======== " + this.name + " (Account #" + this.id + ") ========\n" +
                "Balance: " + this.balance + " SAR\n" +
                "========================================";
    }
}
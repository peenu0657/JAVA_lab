class Bank {
    private double balance;   // invariant: balance is never negative

    // Accessor
    public double getBalance() {
        return balance;
    }

    // Mutator
    public final void setBalance(double amount) {
        if (!Double.isFinite(amount) || amount < 0) {
            System.out.println("Invalid Balance");
            return;
        }
        balance = amount;
    }

    public void showBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public void deposit(int amount) {
        if (amount <= 0) {
            System.out.println("Invalid Amount");
            return;
        }

        setBalance(balance + amount);
        System.out.println("Deposited: " + amount);
        showBalance();
    }

    public void withdrawn(int amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Withdrawal not possible");
            return;
        }

        setBalance(balance - amount);
        System.out.println("Withdrawn: " + amount);
        showBalance();
    }
}

class SavingsAccount extends Bank {

    private static final double interest = 0.05;

    public void addInterest() {
        System.out.println("Before interest added:");
        showBalance();

        setBalance(getBalance() + getBalance() * interest);

        System.out.println("After interest added:");
        showBalance();
    }
}

public class BankDemo {

    static void test(String name, boolean passed) {
        System.out.println((passed ? "PASS: " : "FAIL: ") + name);
    }

    public static void main(String[] args) {

        SavingsAccount obj = new SavingsAccount();

        obj.setBalance(10000);
        obj.showBalance();
        obj.deposit(100);
        obj.withdrawn(100);
        obj.addInterest();

        System.out.println("\n--- Test Cases ---");
        double before = obj.getBalance();

        obj.withdrawn(50000);
        test("Overdraw rejected", obj.getBalance() == before);

        obj.withdrawn(-500);
        test("Negative withdrawal rejected", obj.getBalance() == before);

        obj.deposit(-20000);
        test("Negative deposit rejected", obj.getBalance() == before);

        obj.setBalance(-1);
        test("Negative balance rejected", obj.getBalance() == before);

        obj.setBalance(Double.NaN);
        test("NaN balance rejected", obj.getBalance() == before);

        // obj.balance = -100;   // compile error: balance is private
    }
}
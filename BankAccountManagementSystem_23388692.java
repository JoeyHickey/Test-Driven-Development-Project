import java.util.HashMap;
import java.util.Map;
public class BankAccountManagementSystem_23388692 {

    private Map<Integer, Double> accounts;

    public BankAccountManagementSystem_23388692() {
        this.accounts = new HashMap<>();
    }

    //req 1: account created
    public boolean createAccount(int accountNumber, double initialBalance) {
        if(initialBalance > 0 && !accounts.containsKey(accountNumber)) {
            accounts.put(accountNumber, initialBalance);
            return true;
        }
        return false;
    }

    //req 2: deposit
    public double deposit(int accountNumber, double amount) {
        if (amount <= 0) {
            return -1.0;
        }

        double balance = accounts.get(accountNumber);
        balance += amount;
        accounts.put(accountNumber, balance);
        return balance;
    }

    //req 3: withdrawal
    public double withdraw(int accountNumber, double amount) {
        double balance = accounts.get(accountNumber);

        if (amount <= 0) {
            return -1.0;
        } //req 4: overdraft protection
        else if (amount > balance) {
            return -1.0;
        }

        balance -= amount;
        accounts.put(accountNumber, balance);
        return balance;
    }

    //req 5: balance inquiry
    public double balanceInquiry(int accountNumber) {
        double balance;

        balance = accounts.get(accountNumber);

        return balance;
    }
}
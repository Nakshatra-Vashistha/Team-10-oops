import java.util.ArrayList;
import java.util.HashMap;

public class BankingApp {

    
    private HashMap<Integer, account> accounts = new HashMap<>();

    
    public static class account {
        int acc_no;
        double balance;

        account(int acc_no, double balance) {
            this.acc_no = acc_no;
            this.balance = balance;
        }

        public int getAccNo() {
            return acc_no;
        }

        public double getBalance() {
            return balance;
        }

        public void setBalance(double balance) {
            this.balance = balance;
        }
    }

    
    public static class customer extends account {

        customer(int acc_no, double balance) {
            super(acc_no, balance);
        }

        public void deposit(double amount) {
            this.balance += amount;
        }

        public void withdraw(double amount) {
            if (this.balance >= amount) {
                this.balance -= amount;
            } else {
                System.out.println("Insufficient balance");
            }
        }
    }

    

    public void addUser(int acc_no, double balance) {
        account acc = new account(acc_no, balance);
        accounts.put(acc_no, acc);
        System.out.println("User added: " + acc_no);
    }

    public void removeUser(int acc_no) {
        if (accounts.containsKey(acc_no)) {
            accounts.remove(acc_no);
            System.out.println("User removed: " + acc_no);
        } else {
            System.out.println("Account does not exist.");
        }
    }

    public ArrayList<Integer> getAllUsers() {
        return new ArrayList<>(accounts.keySet());
    }

    public account getAccount(int acc_no) {
        return accounts.get(acc_no);
    }

    
    public static void main(String[] args) {

        BankingApp app = new BankingApp();

        
        app.addUser(12345, 1000.0);
        account acc = app.getAccount(12345);

        
        customer cust = new customer(acc.acc_no, acc.balance);

       
        cust.deposit(500);
        System.out.println("Balance after deposit: " + cust.getBalance());

        
        cust.withdraw(200);
        System.out.println("Balance after withdrawal: " + cust.getBalance());
    }
}

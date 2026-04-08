import java.util.*;

class Account {
    int accountNumber;
    String name;
    String password;
    double balance;
    List<String> transactions = new ArrayList<>();

    public Account(int accountNumber, String name, String password, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.password = password;
        this.balance = balance;
        transactions.add("Account created with balance: " + balance);
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add("Deposited: " + amount + " | Balance: " + balance);
        System.out.println("Deposit successful! Current Balance: " + balance);
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Error: Insufficient funds!");
        } else {
            balance -= amount;
            transactions.add("Withdrawn: " + amount + " | Balance: " + balance);
            System.out.println("Withdrawal successful! Current Balance: " + balance);
        }
    }

    public void showTransactions() {
        System.out.println("\n--- Account Statement ---");
        for (String t : transactions) {
            System.out.println(t);
        }
    }
}

public class BankingSystem {
    static Scanner sc = new Scanner(System.in);
    static List<Account> accounts = new ArrayList<>();
    static int accCounter = 1001;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> register();
                case 2 -> login();
                case 3 -> {
                    System.out.println("Thank you!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void register() {
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Set Password: ");
        String password = sc.nextLine();

        System.out.print("Initial Deposit: ");
        double balance = sc.nextDouble();

        int accNo = accCounter++;

        Account acc = new Account(accNo, name, password, balance);
        accounts.add(acc);

        System.out.println("Registration Successful!");
        System.out.println("Your Account Number: " + accNo);
    }

    static void login() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        Account user = findAccount(accNo);

        if (user != null && user.password.equals(password)) {
            System.out.println("Login Successful!");
            userMenu(user);
        } else {
            System.out.println("Invalid credentials!");
        }
    }

    static void userMenu(Account user) {
        while (true) {
            System.out.println("\n--- Welcome " + user.name + " ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Fund Transfer");
            System.out.println("4. View Statement");
            System.out.println("5. Logout");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter amount: ");
                    double amt = sc.nextDouble();
                    user.deposit(amt);
                }
                case 2 -> {
                    System.out.print("Enter amount: ");
                    double amt = sc.nextDouble();
                    user.withdraw(amt);
                }
                case 3 -> transfer(user);
                case 4 -> user.showTransactions();
                case 5 -> {
                    System.out.println("Logged out!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void transfer(Account sender) {
        System.out.print("Enter receiver account number: ");
        int accNo = sc.nextInt();

        Account receiver = findAccount(accNo);

        if (receiver == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        if (amount > sender.balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        sender.balance -= amount;
        receiver.balance += amount;

        sender.transactions.add("Transferred " + amount + " to Acc " + accNo);
        receiver.transactions.add("Received " + amount + " from Acc " + sender.accountNumber);

        System.out.println("Transfer successful!");
    }

    static Account findAccount(int accNo) {
        for (Account acc : accounts) {
            if (acc.accountNumber == accNo) {
                return acc;
            }
        }
        return null;
    }
}

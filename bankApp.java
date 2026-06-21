import java.util.*;

class Account {
    private String name;
    private int pin;
    private double balance;

    public Account(String name, int pin) {
        this.name = name;
        this.pin = pin;
        this.balance = 0.0;
    }

    public String getName() {
        return name;
    }

    public boolean authenticate(int pin) {
        return this.pin == pin;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        balance += amount;
        System.out.println("Deposit successful. New balance: " + balance);
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds!");
        }
        balance -= amount;
        System.out.println("Withdrawal successful. New balance: " + balance);
    }

    public void transfer(Account receiver, double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds!");
        }
        this.balance -= amount;
        receiver.balance += amount;
        System.out.println("Transfer successful!");
    }
}

public class bankApp {
    static Scanner scanner = new Scanner(System.in);
    static Map<String, Account> accounts = new HashMap<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- BANK SYSTEM ---");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid option");
            }
        }
    }

    static void createAccount() {
        System.out.print("Enter name: ");
        String name = scanner.next();

        System.out.print("Set PIN (numbers only): ");
        int pin = scanner.nextInt();

        accounts.put(name, new Account(name, pin));
        System.out.println("Account created successfully!");
    }

    static void login() {
        System.out.print("Enter name: ");
        String name = scanner.next();

        if (!accounts.containsKey(name)) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter PIN: ");
        int pin = scanner.nextInt();

        Account acc = accounts.get(name);

        if (!acc.authenticate(pin)) {
            System.out.println("Wrong PIN!");
            return;
        }

        System.out.println("Login successful!");

        userMenu(acc);
    }

    static void userMenu(Account acc) {
        while (true) {
            System.out.println("\n--- Welcome " + acc.getName() + " ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Logout");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.println("Balance: " + acc.getBalance());
                        break;

                    case 2:
                        System.out.print("Enter amount: ");
                        double deposit = scanner.nextDouble();
                        acc.deposit(deposit);
                        break;

                    case 3:
                        System.out.print("Enter amount: ");
                        double withdraw = scanner.nextDouble();
                        acc.withdraw(withdraw);
                        break;

                    case 4:
                        System.out.print("Enter receiver name: ");
                        String receiverName = scanner.next();

                        if (!accounts.containsKey(receiverName)) {
                            System.out.println("Receiver not found!");
                            break;
                        }

                        System.out.print("Enter amount: ");
                        double amount = scanner.nextDouble();

                        acc.transfer(accounts.get(receiverName), amount);
                        break;

                    case 5:
                        System.out.println("Logged out.");
                        return;

                    default:
                        System.out.println("Invalid option");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
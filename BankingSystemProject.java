import java.util.Scanner;

abstract class AbstractBankSystem {
    abstract void addCustomer(String name, int accountNumber, double balance);

    abstract void removeCustomer(int accountNumber);

    abstract void displayCustomers(boolean forward);

    abstract CustomerNode findCustomer(int accountNumber);

    abstract void deposit(int accountNumber, double amount);

    abstract void withdraw(int accountNumber, double amount);
}

class CustomerNode {
    String name;
    int accountNumber;
    double balance;
    CustomerNode next, prev;

    CustomerNode(String n, int acc, double bal) {
        name = n;
        accountNumber = acc;
        balance = bal;
    }
}

class BankDoubleLinkedList extends AbstractBankSystem {
    private CustomerNode head, tail;

    public void addCustomer(String name, int accNo, double bal) {
        CustomerNode node = new CustomerNode(name, accNo, bal);
        if (head == null)
            head = tail = node;
        else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
        System.out.println("Customer added.");
    }

    public void removeCustomer(int accNo) {
        CustomerNode c = findCustomer(accNo);
        if (c == null) {
            System.out.println("Not found.");
            return;
        }
        if (c.prev != null)
            c.prev.next = c.next;
        else
            head = c.next;
        if (c.next != null)
            c.next.prev = c.prev;
        else
            tail = c.prev;
        System.out.println("Customer removed.");
    }

    public void displayCustomers(boolean forward) {
        CustomerNode c = forward ? head : tail;
        if (c == null) {
            System.out.println("No customers.");
            return;
        }
        while (c != null) {
            System.out.println("Name: " + c.name + ", Acc: " + c.accountNumber + ", ₹" + c.balance);
            c = forward ? c.next : c.prev;
        }
    }

    public CustomerNode findCustomer(int accNo) {
        for (CustomerNode c = head; c != null; c = c.next)
            if (c.accountNumber == accNo)
                return c;
        return null;
    }

    public void deposit(int accNo, double amt) {
        CustomerNode c = findCustomer(accNo);
        if (c == null) {
            System.out.println("Not found.");
            return;
        }
        c.balance += amt;
        System.out.println("Deposit successful. New Balance: ₹" + c.balance);
    }

    public void withdraw(int accNo, double amt) {
        CustomerNode c = findCustomer(accNo);
        if (c == null) {
            System.out.println("Not found.");
            return;
        }
        if (c.balance >= amt) {
            c.balance -= amt;
            System.out.println("Withdrawal successful. New Balance: ₹" + c.balance);
        } else
            System.out.println("Insufficient funds.");
    }
}

public class BankingSystemProject {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AbstractBankSystem bank = new BankDoubleLinkedList();
        int ch;
        do {
            System.out.println("\nWelcome To My Bank.");
            System.out.println(
                    "\n1.Add \n2.View(Forward) \n3.View(Backward) \n4.Del \n5.Search \n6.Deposit \n7.Withdraw \n8.Exit");
            ch = sc.nextInt();
            sc.nextLine();
            switch (ch) {
                case 1 -> {
                    System.out.print("Name: ");
                    String n = sc.nextLine();
                    System.out.print("Acc#: ");
                    int acc = sc.nextInt();
                    System.out.print("Bal: ");
                    double bal = sc.nextDouble();
                    bank.addCustomer(n, acc, bal);
                }
                case 2 -> bank.displayCustomers(true);
                case 3 -> bank.displayCustomers(false);
                case 4 -> {
                    System.out.print("Acc#: ");
                    bank.removeCustomer(sc.nextInt());
                }
                case 5 -> {
                    System.out.print("Acc#: ");
                    CustomerNode c = bank.findCustomer(sc.nextInt());
                    System.out.println(c == null ? "Not found." : "Name: " + c.name + ", Bal: ₹" + c.balance);
                }
                case 6 -> {
                    System.out.print("Acc#: ");
                    int a = sc.nextInt();
                    System.out.print("Amt: ");
                    bank.deposit(a, sc.nextDouble());
                }
                case 7 -> {
                    System.out.print("Acc#: ");
                    int a = sc.nextInt();
                    System.out.print("Amt: ");
                    bank.withdraw(a, sc.nextDouble());
                }
                case 8 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid.");
            }
        } while (ch != 8);
        sc.close();
    }
}
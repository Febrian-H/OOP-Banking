package Banking;

import java.util.Scanner;

public class Driver {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank("TestBank");

        boolean running = true;

        while (running) {

            System.out.println("\n===== " + bank.getBankName() + " =====");
            System.out.println("1. Bank Admin");
            System.out.println("2. Customer");
            System.out.println("3. Quit");
            System.out.print("Choose option: ");
            int mainChoice = sc.nextInt();
            sc.nextLine();

            switch (mainChoice) {

                // ================= ADMIN =================
                case 1:
                    boolean caseLoop = true;
                    while (caseLoop) {
                        System.out.println("\n--- ADMIN MENU ---");
                        System.out.println("1. Add Customer");
                        System.out.println("2. Search Customer");
                        System.out.println("3. Delete Customer");
                        System.out.println("4. Display Customers");
                        System.out.println("5. Create Account");
                        System.out.println("0. Exit");
                        System.out.print("Enter choice: ");
                        int adminChoice = sc.nextInt();
                        sc.nextLine();

                        switch (adminChoice) {

                            case 1: // Add Customer
                                System.out.print("First name: ");
                                String f = sc.nextLine();
                                System.out.print("Last name: ");
                                String l = sc.nextLine();
                                bank.addCustomer(f, l);
                                System.out.println("Customer added.");
                                break;

                            case 2: // Search Customer
                                System.out.print("Enter first name: ");
                                String search = sc.nextLine();

                                for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
                                    Customer c = bank.getCustomer(i);
                                    if (c.getFirstName().equalsIgnoreCase(search)) {
                                        System.out.println("Found: "
                                                + c.getFirstName() + " "
                                                + c.getLastName());

                                        if (c.getAccount() != null) {
                                            System.out.println("Balance: "
                                                    + c.getAccount().getBalance());
                                        } else {
                                            System.out.println("No account yet.");
                                        }
                                    }
                                }
                                break;

                            case 3: // Delete (NOT POSSIBLE WITH CURRENT BANK CLASS)
                                    System.out.print("Enter first name to delete: ");
                                    String deleteName = sc.nextLine();

                                    if (bank.removeCustomer(deleteName)) {
                                        System.out.println("Customer deleted successfully.");
                                    } else {
                                        System.out.println("Customer not found.");
                                    }
                                break;

                            case 4: // Display Customers
                                for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
                                    Customer c = bank.getCustomer(i);
                                    System.out.println(c.getFirstName() + " "
                                            + c.getLastName());
                                }
                                break;

                            case 5: // Create Account
                                System.out.print("Enter first name: ");
                                String name = sc.nextLine();

                                for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
                                    Customer c = bank.getCustomer(i);
                                    if (c.getFirstName().equalsIgnoreCase(name)) {

                                        System.out.print("Initial balance: ");
                                        double bal = sc.nextDouble();
                                        sc.nextLine();

                                        c.setAccount(new Account(bal));
                                        System.out.println("Account created.");
                                    }
                                }
                                break;
                            case 0:
                                caseLoop = false;
                                System.out.println("Admin menu closed.");
                                break;

                            default:
                                System.out.println("Invalid input.");
                                break;
                        }
                    }
                    break;
                    

                // ================= CUSTOMER =================
                case 2:

                    System.out.print("Enter your first name: ");
                    String custName = sc.nextLine();

                    Customer current = null;

                    for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
                        Customer c = bank.getCustomer(i);
                        if (c.getFirstName().equalsIgnoreCase(custName)) {
                            current = c;
                            break;
                        }
                    }

                    if (current == null) {
                        System.out.println("Customer not found.");
                        break;
                    }

                    if (current.getAccount() == null) {
                        System.out.println("No account found.");
                        break;
                    }

                    caseLoop = true;
                    while (caseLoop) {
                        System.out.println("\n1. Balance Inquiry");
                        System.out.println("2. Deposit");
                        System.out.println("3. Withdraw");
                        System.out.println("4. Transfer");
                        System.out.println("0. Exit");
                        
                        System.out.print("Choose option: ");
                        int custChoice = sc.nextInt();
                        sc.nextLine();

                        switch (custChoice) {

                            case 1:
                                System.out.println("Balance: "
                                        + current.getAccount().getBalance());
                                break;

                            case 2:
                                System.out.print("Amount: ");
                                double dep = sc.nextDouble();
                                sc.nextLine();

                                if (current.getAccount().deposit(dep))
                                    System.out.println("Deposit successful.");
                                else
                                    System.out.println("Deposit failed.");
                                break;

                            case 3:
                                System.out.print("Amount: ");
                                double wd = sc.nextDouble();
                                sc.nextLine();

                                if (current.getAccount().withdraw(wd))
                                    System.out.println("Withdrawal successful.");
                                else
                                    System.out.println("Insufficient funds.");
                                break;

                            case 4: // Transfer
                                System.out.print("Transfer to (first name): ");
                                String targetName = sc.nextLine();

                                Customer target = null;

                                for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
                                    Customer c = bank.getCustomer(i);
                                    if (c.getFirstName().equalsIgnoreCase(targetName)) {
                                        target = c;
                                        break;
                                    }
                                }

                                if (target == null || target.getAccount() == null) {
                                    System.out.println("Target account not found.");
                                    break;
                                }

                                System.out.print("Amount: ");
                                double amt = sc.nextDouble();
                                sc.nextLine();

                                if (current.getAccount().withdraw(amt)) {
                                    target.getAccount().deposit(amt);
                                    System.out.println("Transfer successful.");
                                } else {
                                    System.out.println("Insufficient funds.");
                                }
                                break;
                            case 0:
                                caseLoop = false;
                                System.out.println("Customer menu closed.");
                                break;
                        }
                    }
                    
                    break;

                case 3:
                    running = false;
                    break;
            }
        }

        System.out.println("System terminated.");
        sc.close();
    }
}
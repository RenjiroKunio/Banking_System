package Banking;

public class Driver {
    public static void main(String[] args){
        /*
            Simulate a simple system that would be able to do the following transactions:
        
        Bank Admin
            1. Add Customer
            2. Search Customer (by First Name)and Display Customer Details
            3. Delete a Customer
            4. Dispay customers
            5. Create an account for a customer
        
        Customer
            1. Balance Inquiry
            2. Deposit
            3. Withdraw
            4. Transfer (to a different account)
        
        [Note: program only terminates once the admin or customer quits it]
        
        Save the files in a gitHub repo and send to jude.j.l.martinez@gmail.com on or before midnight today
        */
                java.util.Scanner sc = new java.util.Scanner(System.in);
        Bank bank = new Bank("Bank Ku");

        boolean running = true;

        while (running) {

            System.out.println("\n==== " + bank.getBankName() + " ====");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Quit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            // ================= ADMIN =================
            if (choice == 1) {

                boolean adminMenu = true;

                while (adminMenu) {

                    System.out.println("\n--- ADMIN MENU ---");
                    System.out.println("1. Add Customer");
                    System.out.println("2. Search Customer");
                    System.out.println("3. Delete Customer");
                    System.out.println("4. Display Customers");
                    System.out.println("5. Create Account");
                    System.out.println("6. Back");
                    System.out.print("Choose option: ");

                    int adminChoice = sc.nextInt();
                    sc.nextLine();

                    if (adminChoice == 1) {

                        System.out.print("First Name: ");
                        String f = sc.nextLine();
                        System.out.print("Last Name: ");
                        String l = sc.nextLine();

                        bank.addCustomer(f, l);
                        System.out.println("Customer added successfully.");

                    } 
                    else if (adminChoice == 2) {

                        System.out.print("Enter First Name: ");
                        String name = sc.nextLine();

                        Customer found = null;

                        for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
                            Customer temp = bank.getCustomer(i);
                            if (temp.getFirstName().equalsIgnoreCase(name)) {
                                found = temp;
                                break;
                            }
                        }

                        if (found != null) {
                            System.out.println("Found: " +
                                    found.getFirstName() + " " +
                                    found.getlastName());
                        } else {
                            System.out.println("Customer not found.");
                        }

                    } 
                    else if (adminChoice == 3) {

                        System.out.print("Enter First Name to delete: ");
                        String name = sc.nextLine();

                        if (bank.deleteCustomer(name)) {
                            System.out.println("Customer deleted successfully.");
                        } else {
                            System.out.println("Customer not found.");
                        }

                    } 
                    else if (adminChoice == 4) {

                        if (bank.getNumberOfCustomers() == 0) {
                            System.out.println("No customers available.");
                        } else {
                            for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
                                Customer c = bank.getCustomer(i);
                                System.out.println((i + 1) + ". " +
                                        c.getFirstName() + " " +
                                        c.getlastName());
                            }
                        }

                    } 
                    else if (adminChoice == 5) {

                        System.out.print("Enter First Name: ");
                        String name = sc.nextLine();

                        Customer cust = null;

                        for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
                            Customer temp = bank.getCustomer(i);
                            if (temp.getFirstName().equalsIgnoreCase(name)) {
                                cust = temp;
                                break;
                            }
                        }

                        if (cust != null) {
                            System.out.print("Initial Balance: ");
                            double bal = sc.nextDouble();
                            sc.nextLine();
                            cust.setAccount(new Account(bal));
                            System.out.println("Account created successfully.");
                        } else {
                            System.out.println("Customer not found.");
                        }

                    } 
                    else if (adminChoice == 6) {
                        adminMenu = false;
                    } 
                    else {
                        System.out.println("Invalid option.");
                    }
                }

            }

            // ================= CUSTOMER =================
            else if (choice == 2) {

                System.out.print("Enter your First Name: ");
                String name = sc.nextLine();

                Customer customer = null;

                for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
                    Customer temp = bank.getCustomer(i);
                    if (temp.getFirstName().equalsIgnoreCase(name)) {
                        customer = temp;
                        break;
                    }
                }

                if (customer == null || customer.getAccount() == null) {
                    System.out.println("Customer or account not found.");
                    continue;
                }

                boolean customerMenu = true;

                while (customerMenu) {

                    System.out.println("\n--- CUSTOMER MENU ---");
                    System.out.println("1. Balance Inquiry");
                    System.out.println("2. Deposit");
                    System.out.println("3. Withdraw");
                    System.out.println("4. Transfer");
                    System.out.println("5. Back");
                    System.out.print("Choose option: ");

                    int custChoice = sc.nextInt();

                    if (custChoice == 1) {

                        System.out.println("Balance: " +
                                customer.getAccount().getBalance());

                    } 
                    else if (custChoice == 2) {

                        System.out.print("Amount to deposit: ");
                        double dep = sc.nextDouble();
                        if (customer.getAccount().deposit(dep)) {
                            System.out.println("Deposit successful.");
                        } else {
                            System.out.println("Deposit failed.");
                        }

                    } 
                    else if (custChoice == 3) {

                        System.out.print("Amount to withdraw: ");
                        double wit = sc.nextDouble();
                        if (customer.getAccount().withdraw(wit)) {
                            System.out.println("Withdraw successful.");
                        } else {
                            System.out.println("Withdraw failed.");
                        }

                    } 
                    else if (custChoice == 4) {

                        sc.nextLine();
                        System.out.print("Transfer to (First Name): ");
                        String targetName = sc.nextLine();

                        Customer target = null;

                        for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
                            Customer temp = bank.getCustomer(i);
                            if (temp.getFirstName().equalsIgnoreCase(targetName)) {
                                target = temp;
                                break;
                            }
                        }

                        if (target != null && target.getAccount() != null) {

                            System.out.print("Amount to transfer: ");
                            double amt = sc.nextDouble();

                            if (customer.getAccount().withdraw(amt)) {
                                target.getAccount().deposit(amt);
                                System.out.println("Transfer successful.");
                            } else {
                                System.out.println("Transfer failed.");
                            }

                        } else {
                            System.out.println("Target account not found.");
                        }

                    } 
                    else if (custChoice == 5) {
                        customerMenu = false;
                    } 
                    else {
                        System.out.println("Invalid option.");
                    }
                }
            }

            else if (choice == 3) {
                running = false;
                System.out.println("System terminated.");
            }

            else {
                System.out.println("Invalid option.");
            }
        }

        sc.close();
        
        
        
        
        
        
        
        
        
        
        
        /*
        Bank b1 = new Bank("Banku Ku");
        
        b1.addCustomer("Nelson", "Fernandes");
        b1.addCustomer("Bags", "Adit");
        b1.addCustomer("Ali", "Sam");
        b1.addCustomer("Simran", "Trish");
        
        System.out.println("Number of Customers: "+b1.getNumberOfCustomers());
        
        System.out.println("Customer: "+b1.getCustomer(0).getFirstName());
        
        //create an account for the customer
        
        b1.getCustomer(0).setAccount(new Account(1500));
        
        System.out.println("Created an account for "+ b1.getCustomer(0).getFirstName());
        System.out.println("with an initial balance of "+ b1.getCustomer(0).getAccount().getBalance());
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        /*Customer c1 = new Customer("Adler","Covenant");
        
        c1.setAccount(new Account(1000));
        
        System.out.println("Created an account for "+ c1.getFirstName()+" "+c1.getLastName());
        System.out.println("with an initial balance of "+ c1.getAccount().getBalance());
        
        if(c1.getAccount().withdraw(500)){
            System.out.println("Withdrawal successful: remaining balance is "+ c1.getAccount().getBalance());
        }else{
            System.out.println("Withdrawal failed: remaining balance is "+ c1.getAccount().getBalance());
        }
        
        if(c1.getAccount().deposit(500)){
            System.out.println("Deposit successful: remaining balance is "+ c1.getAccount().getBalance());
        }else{
            System.out.println("Deposit failed: remaining balance is "+ c1.getAccount().getBalance());
        }*/
    }
}

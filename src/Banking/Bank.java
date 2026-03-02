package Banking;

import java.util.ArrayList;

public class Bank {
    private ArrayList<Customer> customers = new ArrayList<>(); //instance variable
    private String bankName; //instance variable
    private static int numberOfCustomers; //class variable

    public Bank(String bankName) {
        this.bankName = bankName;
    }
    
    public void addCustomer(String f, String l){
        customers.add(new Customer(f,l));
        numberOfCustomers++;
    }
    
    public int getNumberOfCustomers(){
        return numberOfCustomers;
    }
    
    public Customer getCustomer(int index){
        return customers.get(index);
    }

    public String getBankName() {
        return bankName;
    }

    public boolean deleteCustomer(String name) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getFirstName().equalsIgnoreCase(name)) {
                customers.remove(i);
                numberOfCustomers--;
                return true;
            }
        }
        return false;
    }
        
}

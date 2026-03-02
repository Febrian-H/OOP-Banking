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

    // Remove customer by first name
    public boolean removeCustomer(String firstName) {

        for (int i = 0; i < customers.size(); i++) {

            if (customers.get(i).getFirstName()
                    .equalsIgnoreCase(firstName)) {

                customers.remove(i);
                numberOfCustomers--;
                return true; // successfully removed
            }
        }

        return false; // customer not found
    }
}

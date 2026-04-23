package supermarket;

public class Customer {

    private String customerId;
    private String customerName;
    private String phoneNumber;


    public Customer() {
        this.customerId   = "C000";
        this.customerName = "Walk-in Customer";
        this.phoneNumber  = "N/A";
    }


    public Customer(String customerId, String customerName, String phoneNumber) {
        this.customerId   = customerId;
        this.customerName = customerName;
        this.phoneNumber  = phoneNumber;
    }


    public String getCustomerId()   { return customerId; }
    public String getCustomerName() { return customerName; }
    public String getPhoneNumber()  { return phoneNumber; }


    public void setCustomerId(String customerId)     { this.customerId = customerId; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setPhoneNumber(String phoneNumber)   { this.phoneNumber = phoneNumber; }


    @Override
    public String toString() {
        return "=== Customer Details ===" +
               "\n  ID    : " + customerId +
               "\n  Name  : " + customerName +
               "\n  Phone : " + phoneNumber;
    }
}

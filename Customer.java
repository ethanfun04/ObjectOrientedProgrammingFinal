package finalproject;

public class Customer {
    private String customerName;
    private String customerAddress;
    private String booksBought;

    public Customer(String customerName, String customerAddress, String booksBought) {
        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.booksBought = booksBought;
    }

    //Gets The Customer Name 
    public String getCustomerName() {
        return customerName;
    }

    //Gets The Customer Address
    public String getCustomerAddress() {
        return customerAddress;
    }

    //Gets The Customer's Bought Book(s)
    public String getBooksBought() {
        return booksBought;
    }

    //Sets The Books Bought As It Changes Mid Program
    public void setBooksBought(String booksBought) {
        this.booksBought = booksBought;
    }
}

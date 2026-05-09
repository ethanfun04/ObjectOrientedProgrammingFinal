package finalproject;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class FinalProject {

    public static void main(String[] args) {
        // Initialize the inventory manager and customer list
        InventoryManager inventoryManager = new InventoryManager();
        List<Customer> customers = new ArrayList<>();
        
        // Loads The Data From books.dat & customers.dat Files
        FileLoader.loadBooksFromFile("books.dat", inventoryManager);
        FileLoader.loadCustomersFromFile("customers.dat", customers);

        Scanner scanner = new Scanner(System.in);
        boolean isTrue = true;
        
        // Main Loop That Views Inventory, Customers, Purchases Books, And Generates Reports
        while (isTrue) {
            // Display the menu options
            System.out.println("Enter The Number Based On The Action You Would Like To Perform, Enter Exit To Quit:");
            System.out.println("1. View Inventory");
            System.out.println("2. View Customers");
            System.out.println("3. Purchase Books");
            System.out.println("4. Generate Reports");
            
            String menu = scanner.nextLine();

            //Runs Specific Code Based On User's Input
            //Leaves The Loop And Ends The Program If User Enters "Exit"
            if (menu.equalsIgnoreCase("exit")) {
                isTrue = false;
            //Displays Inventory If User Enters "1"
            } else if (menu.equals("1")) {
                //Pulls displayInventory() Method From InventoryManager
                inventoryManager.displayInventory();
            //Displays Customers If User Enters "2"
            } else if (menu.equals("2")) {
                //Creates A List, Inserting Names, Addresses, And Books Purchased
                System.out.println("Customer List:");
                for (Customer customer : customers) {
                    System.out.println("Name: " + customer.getCustomerName() + ", Address: " + customer.getCustomerAddress());
                    System.out.println("Books Purchased: " + customer.getBooksBought());
                    System.out.println("--------------------------");
                }
            //Displays Inventory If User Enters "3"
            } else if (menu.equals("3")) {
                // Asks For Customer Number, Sees Size Of Customers TO Determine Customer Number Range
                System.out.print("Enter your customer number (1 - " + customers.size() + "): ");
                int customerNumber = Integer.parseInt(scanner.nextLine());
                //Checks To Make Sure The Number Is Valid (Isn't 0 Or Less Or More Than The Amount Of Customers In customers.dat)
                if (customerNumber > 0 && customerNumber <= customers.size()) {
                    Customer customer = customers.get(customerNumber - 1);
                    //Asks For ISBN Numbers And Stores The Value
                    System.out.print("Enter ISBN of the book you want to purchase: ");
                    String bookISBN = scanner.nextLine();
                    //Checks To See If A Book Lines Up With The ISBN Number
                    Book book = inventoryManager.getBook(bookISBN);
                    //If The Book Exists, Continues
                    if (book != null) {
                        //Asks For The Quantity Of Books You Would Like And Stors The Value To Use Later
                        System.out.print("Enter the quantity: ");
                        int purchaseQuantity = Integer.parseInt(scanner.nextLine());
                        //Checks To Make Sure The Amount OF Books Being Purchased Is Less Than Or The Same As The Amount Of Books In Stock
                        if (purchaseQuantity <= book.getBookQuantity()) {
                            // Calculates The Total Cost Of The Book(s) Being Purchased
                            double totalCost = book.getBookPrice() * purchaseQuantity;
                            // Updates The Book Inventory
                            book.setBookQuantity(book.getBookQuantity() - purchaseQuantity);

                            // Record The Transaction In A File
                            customer.setBooksBought(customer.getBooksBought() + " " + book.getBookTitle());
                            Transaction.saveTransactionToFile(customerNumber, bookISBN, purchaseQuantity, totalCost);
                            System.out.println("Purchase successful! Total cost: " + totalCost);
                        //Sees There Isn't Enough Books In Stock, Loops
                        } else {
                            System.out.println("Not enough books in stock.");
                        }
                    //Sees The ISBN Number Does Not Match Up With Any Books, Loops
                    } else {
                        System.out.println("Invalid ISBN.");
                    }
                //Sees The Customer Number Does Not Match Up With Any, Loops
                } else {
                    System.out.println("Invalid customer number.");
                }
            //Displays Inventory If User Enters "4"            
            } else if (menu.equals("4")) {
                //Pulls Method From inventoryManager And Displays Inventory
                inventoryManager.displayInventory();
            //Sees Invalid Answer And Asks For New Answer
            } else {
                System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }
}
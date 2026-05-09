package finalproject;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class FileLoader {

    //Reads The Program books.dat
    public static void loadBooksFromFile(String filename, InventoryManager inventoryManager) {
        try (BufferedReader reader = new BufferedReader(new FileReader("books.dat"))) {
            String line;
            // Reads Each Line And Seperates At The Comma-Seperated Data Points Until There Is No More Data To Be Found
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split(",");
                String bookAuthor = fields[0].trim();
                String bookTitle = fields[1].trim();
                String bookISBN = fields[2].trim();
                int bookQuantity = Integer.parseInt(fields[3].trim());
                double bookPrice = Double.parseDouble(fields[4].trim());

                Book book = new Book(bookAuthor, bookTitle, bookISBN, bookQuantity, bookPrice);
                inventoryManager.addBook(book);
            }
        //If There Is A Problrm Reading books.dat, prints problem
        } catch (IOException e) {
            System.out.println("Error reading books.dat file: " + e.getMessage());
        }
    }

    //Reads The Program customers.dat
    public static void loadCustomersFromFile(String filename, List<Customer> customers) {
        try (BufferedReader reader = new BufferedReader(new FileReader("customers.dat"))) {
            String line;
            // Reads Each Line And Seperates At The Comma-Seperated Data Points Until There Is No More Data To Be Found
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split(",");
                String customerName = fields[0].trim();
                String customerAddress = fields[1].trim();
                String booksBought = fields[2].trim();

                Customer customer = new Customer(customerName, customerAddress, booksBought);
                customers.add(customer);
            }
        //If There Is A Problrm Reading customer.dat, prints problem
        } catch (IOException e) {
            System.out.println("Error reading customers.dat: " + e.getMessage());
        }
    }
}
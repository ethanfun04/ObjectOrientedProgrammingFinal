package finalproject;

import java.util.Map;
import java.util.HashMap;

//Method Class That Performs Actions Based Upon What The Program Calls For
public class InventoryManager {
    private Map<String, Book> books;

    //Creates HashMap To Store Inventory
    public InventoryManager() {
        books = new HashMap<>();
    }

    //Adds Book TO Transactions HashMap
    public void addBook(Book book) {
        books.put(book.getBookISBN(), book);
    }

    //
    public Book getBook(String isbn) {
        return books.get(isbn);
    }

    //Gets The Total Amount OF Books
    public int getTotalBooks() {
        return books.size();
    }

    //
    public void displayInventory() {
        for (Book book : books.values()) {
            System.out.printf("Author: %s, Title: %s, ISBN: %s, Quantity: %d, Price: %.2f\n",
                    book.getBookAuthor(), book.getBookTitle(), book.getBookISBN(),
                    book.getBookQuantity(), book.getBookPrice());
        }
    }
}



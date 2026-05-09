package finalproject;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Transaction {

    public static void saveTransactionToFile(int customerNumber, String bookISBN, int purchaseQuantity, double totalCost) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("transactions.dat", true))) {
            writer.write(String.format("Customer %d, ISBN: %s, Quantity: %d, Total Cost: %.2f\n", 
                customerNumber, bookISBN, purchaseQuantity, totalCost));
        } catch (IOException e) {
            System.out.println("Error saving transaction: " + e.getMessage());
        }
    }
}



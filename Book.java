package finalproject;

//Creates Values That Will Be Reflected In The Actual Program
public class Book {
    private String bookAuthor;
    private String bookTitle;
    private String bookISBN;
    private int bookQuantity;
    private double bookPrice;

    //Pulls The Data Of A Book To Be Used In The Main Program
    public Book(String bookAuthor, String bookTitle, String bookISBN, int bookQuantity, double bookPrice) {
        this.bookAuthor = bookAuthor;
        this.bookTitle = bookTitle;
        this.bookISBN = bookISBN;
        this.bookQuantity = bookQuantity;
        this.bookPrice = bookPrice;
    }

    //Gets The Book Author
    public String getBookAuthor() {
        return bookAuthor;
    }

    //Gets The Book Title
    public String getBookTitle() {
        return bookTitle;
    }

    //Gets The Book ISBN
    public String getBookISBN() {
        return bookISBN;
    }

    //Gets The Book Quantity
    public int getBookQuantity() {
        return bookQuantity;
    }

    //Sets The Book Quantity As The Program Goes On (Changes When People Buy Books)
    public void setBookQuantity(int bookQuantity) {
        this.bookQuantity = bookQuantity;
    }

    //Gets The Book Price
    public double getBookPrice() {
        return bookPrice;
    }
}

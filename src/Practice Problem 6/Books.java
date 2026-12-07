public class Books{
    private int bookId;
    private String bookName;
    private String bookAuthor;
    private String yearOfPub;
    private float price;
    private String status;
    Books(int bookId, String bookName, String bookAuthor, String yearOfPub, float price){
        this.bookId = bookId;
        this.bookName = bookName;
        this.bookAuthor = bookAuthor;
        this.yearOfPub = yearOfPub;
        this.price = price;
        this.status = "Available";
    }
    String getBookName(){
        return this.bookName;
    }
    String getStatus(){
        return this.status;
    }
    void setStatus(String status){
        this.status = status;
    }
    void addNewBooks(){
        System.out.println(this.bookName + " has been added to the library");
    }
    void deleteBooks(){
        this.status = "Deleted";
        System.out.println(this.bookName + " has been deleted from the library");
    }
    void displayBookDetails(){
        System.out.println("Book Id : " + this.bookId + "\n" + "Book Name : " + this.bookName + "\n" + "Author : " + this.bookAuthor + "\n" + "Year of publication : " + this.yearOfPub + "\n" + "Price : " + this.price + "\n" + "Status : " + this.status);
    }
    void inquiryBook(){
        System.out.println(this.bookName + " is " + this.status);
    }
}
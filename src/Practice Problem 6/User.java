import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class User{
    private int userID;
    private String userName;
    private String userAddress;
    private int phoneNo;
    User(int userID, String userName, String userAddress, int phoneNo){
        this.userID = userID;
        this.userName = userName;
        this.userAddress = userAddress;
        this.phoneNo = phoneNo;
    }
    int getUserID(){
        return this.userID;
    }
    String getUserName(){
        return this.userName;
    }
    void returnBooks(Books book){
        book.setStatus("Available");
        System.out.println(this.userName + " returned " + book.getBookName());
    }
    int payFine(int lateDays){
        int fine = 0;
        if(lateDays > 0){
            fine = lateDays * 5;
        }
        System.out.println(this.userName + " paid fine : " + fine + " taka");
        return fine;
    }
    void addNewUser(){
        System.out.println("User " + this.userName + " has been added");
    }
    void deleteUser(){
        System.out.println("User " + this.userName + " has been deleted");
    }
    void updateDetails(){
        System.out.println("Details of " + this.userName + " have been updated");
    }
    void bookPurchase(Librarian librarian, Books book){
        librarian.sellBooks(this, book);
    }
}
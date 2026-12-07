public class LibraryManagement {
    public static void main(String[] args){
        Books b1 = new Books(1, "Charulota", "Rabi", "1001", 250.0f);
        Books b2 = new Books(2, "Felu", "Shasha", "2050", 400.5f);
        Books[] shelf = {b1, b2};
        Librarian librarian = new Librarian(1, "Omi");
        Publisher publisher = new Publisher(10, "Anya", "Dhaka", 171122334);
        User u1 = new User(101, "Ramirez", "Sylhet", 181234567);
        User u2 = new User(102, "Karim", "Dhaka", 191234567);
        User[] members = {u1, u2};
        b1.addNewBooks();
        publisher.addPub();
        u1.addNewUser();
        librarian.searchBook("Feluda", shelf);
        librarian.searchBook("Unknown", shelf);
        System.out.println("Member 101 verified : " + librarian.verifyMember(101, members));
        System.out.println("Member 999 verified : " + librarian.verifyMember(999, members));
        librarian.orderBooks(publisher, b2);
        publisher.orderStatus();
        u1.bookPurchase(librarian, b1);
        u2.bookPurchase(librarian, b1);
        b1.inquiryBook();
        u1.returnBooks(b1);
        b1.inquiryBook();
        u1.payFine(5);
        u1.updateDetails();
        b2.deleteBooks();
        publisher.modifyPub();
        publisher.deletePub();
        u2.deleteUser();
    }
}
public class Librarian{
    private int id;
    private String name;
    Librarian(int id, String name){
        this.id = id;
        this.name = name;
    }
    void searchBook(String name, Books[] shelf){
        for(int i = 0; i < shelf.length; i++){
            if(shelf[i].getBookName().equals(name)){
                System.out.println("Book found");
                shelf[i].displayBookDetails();
                return;
            }
        }
        System.out.println("Book not found");
    }
    boolean verifyMember(int id, User[] members){
        for(int i = 0; i < members.length; i++){
            if(members[i].getUserID() == id){
                return true;
            }
        }
        return false;
    }
    void orderBooks(Publisher publisher, Books book){
        System.out.println(this.name + " ordered " + book.getBookName() + " from " + publisher.getName());
    }
    void sellBooks(User user, Books book){
        if(book.getStatus().equals("Available")){
            book.setStatus("Sold");
            System.out.println(this.name + " sold " + book.getBookName() + " to " + user.getUserName());
        }else{
            System.out.println(book.getBookName() + " is not available");
        }
    }
}
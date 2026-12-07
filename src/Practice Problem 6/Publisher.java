public class Publisher{
    private int id;
    private String name;
    private String address;
    private int phoneNo;
    Publisher(int id, String name, String address, int phoneNo){
        this.id = id;
        this.name = name;
        this.address = address;
        this.phoneNo = phoneNo;
    }
    String getName(){
        return this.name;
    }
    void addPub(){
        System.out.println("Publisher " + this.name + " has been added");
    }
    void modifyPub(){
        System.out.println("Publisher " + this.name + " has been modified");
    }
    void deletePub(){
        System.out.println("Publisher " + this.name + " has been deleted");
    }
    void orderStatus(){
        System.out.println("Order from " + this.name + " has been delivered");
    }
}
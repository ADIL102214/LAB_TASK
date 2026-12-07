public class Instructor{
    private int id;
    private String name;
    private String department;
    private String title;
    private CourseOffering[] offerings = new CourseOffering[10];
    private int offeringCount = 0;
    Instructor(int id, String name, String department, String title){
        this.id = id;
        this.name = name;
        this.department = department;
        this.title = title;
    }
    int getId(){
        return this.id;
    }
    String getName(){
        return this.name;
    }
    void displayInstructor(){
        System.out.println("Instructor ID : " + this.id + ", Name : " + this.name + ", Department : " + this.department + ", Title : " + this.title);
    }
    void addOffering(CourseOffering offering){
        this.offerings[this.offeringCount] = offering;
        this.offeringCount++;
    }
    void displayOfferings(){
        for(int i = 0; i < this.offeringCount; i++){
            this.offerings[i].displayOffering();
        }
    }
}
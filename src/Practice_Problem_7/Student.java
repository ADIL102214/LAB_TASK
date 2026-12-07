public class Student{
    private int id;
    private String name;
    private String program;
    private CourseOffering[] offerings = new CourseOffering[10];
    private int offeringCount = 0;
    Student(int id, String name, String program){
        this.id = id;
        this.name = name;
        this.program = program;
    }
    int getId(){
        return this.id;
    }
    String getName(){
        return this.name;
    }
    void displayStudent(){
        System.out.println("Student ID : " + this.id + ", Name : " + this.name + ", Program : " + this.program);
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
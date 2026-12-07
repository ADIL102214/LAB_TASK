public class Course{
    private int id;
    private String syllabus;
    private String title;
    private String credits;
    private String prerequisite;
    private CourseOffering[] offerings = new CourseOffering[10];
    private int offeringCount = 0;
    Course(int id, String syllabus, String title, String credits, String prerequisite){
        this.id = id;
        this.syllabus = syllabus;
        this.title = title;
        this.credits = credits;
        this.prerequisite = prerequisite;
    }
    int getId(){
        return this.id;
    }
    String getTitle(){
        return this.title;
    }
    void displayCourse(){
        System.out.println("Course ID : " + this.id + ", Title : " + this.title + ", Syllabus : " + this.syllabus + ", Credits : " + this.credits + ", Prerequisite : " + this.prerequisite);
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
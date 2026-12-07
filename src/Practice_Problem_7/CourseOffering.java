public class CourseOffering{
    private Student student;
    private Instructor instructor;
    private Course course;
    private String time;
    private int sectionNo;
    private int roomId;
    private int year;
    private String semester;
    CourseOffering(Student student, Instructor instructor, Course course, String time, int sectionNo, int roomId, int year, String semester){
        this.student = student;
        this.instructor = instructor;
        this.course = course;
        this.time = time;
        this.sectionNo = sectionNo;
        this.roomId = roomId;
        this.year = year;
        this.semester = semester;
        student.addOffering(this);
        instructor.addOffering(this);
        course.addOffering(this);
    }
    void displayOffering(){
        System.out.println("Student : " + this.student.getName() + ", Instructor : " + this.instructor.getName() + ", Course : " + this.course.getTitle());
        System.out.println("Time : " + this.time + ", Section : " + this.sectionNo + ", Room : " + this.roomId + ", Year : " + this.year + ", Semester : " + this.semester);
    }
}
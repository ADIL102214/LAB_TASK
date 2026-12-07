public class CourseManagement {
    public static void main(String[] args){
        Student s1 = new Student(1001, "Halaand Iqbal", "CSE");
        Student s2 = new Student(1002, "Karim Benzema", "SWE");
        Instructor i1 = new Instructor(501, "Messi", "CSE", "Professor");
        Course c1 = new Course(301, "Dribling", "passing", "3.0", "Basic");
        Course c2 = new Course(302, "Acting", "Diving", "3.0", "Advance");
        CourseOffering o1 = new CourseOffering(s1, i1, c1, "Shokal", 1, 204, 2026, "A");
        CourseOffering o2 = new CourseOffering(s2, i1, c2, "Raat", 2, 205, 2026, "B");
        s1.displayStudent();
        s2.displayStudent();
        i1.displayInstructor();
        c1.displayCourse();
        c2.displayCourse();
        System.out.println("Offerings of Halaand");
        s1.displayOfferings();
        System.out.println("Offerings of Messi");
        i1.displayOfferings();
        System.out.println("Offerings of D");
        c2.displayOfferings();
    }
}
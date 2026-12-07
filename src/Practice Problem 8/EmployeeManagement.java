class Employee{
    private String name;
    private int id;
    private String department;
    Employee(String name, int id, String department){
        this.name = name;
        this.id = id;
        this.department = department;
    }
    double calculatePay(){
        return 0;
    }
    void displayEmployee(){
        System.out.println("Name : " + this.name + ", ID : " + this.id + ", Department : " + this.department);
    }
}
class FullTimeEmployee extends Employee{
    private double fixedSalary;
    FullTimeEmployee(String name, int id, String department, double fixedSalary){
        super(name, id, department);
        this.fixedSalary = fixedSalary;
    }
    double calculatePay(){
        return this.fixedSalary;
    }
}
class PartTimeEmployee extends Employee{
    private double hourlyRate;
    private int hoursWorked;
    PartTimeEmployee(String name, int id, String department, double hourlyRate, int hoursWorked){
        super(name, id, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    double calculatePay(){
        return this.hourlyRate * this.hoursWorked;
    }
}
class ContractEmployee extends Employee{
    private String projectName;
    private double contractAmount;
    ContractEmployee(String name, int id, String department, String projectName, double contractAmount){
        super(name, id, department);
        this.projectName = projectName;
        this.contractAmount = contractAmount;
    }
    double calculatePay(){
        return this.contractAmount;
    }
    void displayEmployee(){
        super.displayEmployee();
        System.out.println("Project : " + this.projectName);
    }
}
public class EmployeeManagement {
    public static void main(String[] args){
        Employee[] employees = new Employee[3];
        employees[0] = new FullTimeEmployee("Robi", 1, "Rob", 50000);
        employees[1] = new PartTimeEmployee("Bkash", 2, "Overrated", 300, 80);
        employees[2] = new ContractEmployee("Nagad", 3, "Tel", "projcet igi", 75000);
        for(int i = 0; i < employees.length; i++){
            employees[i].displayEmployee();
            System.out.printf("Pay : %.2f\n", employees[i].calculatePay());
        }
    }
}
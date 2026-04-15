package OOPs;

public class PermanentEmployee extends Employee {
    double basicSalary;
    double bonus;

    public PermanentEmployee(int empId, String name, double basicSalary, double bonus) {
        super(empId, name);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }
    @Override
    double calculateSalary() {
        return basicSalary + bonus;
    }
    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Basic Salary  : " + basicSalary);
        System.out.println("Bonus         : " + bonus);
        System.out.println("Salary        : " + calculateSalary());
    }
}

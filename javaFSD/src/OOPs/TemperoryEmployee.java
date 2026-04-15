package OOPs;

public class TemperoryEmployee extends Employee {
    int hoursWorked;
    double ratePerHour;

    public TemperoryEmployee(int empId, String name, int hoursWorked, double ratePerHour) {
        super(empId, name);
        this.hoursWorked = hoursWorked;
        this.ratePerHour = ratePerHour;
    }
    @Override
    double calculateSalary() {
        return hoursWorked * ratePerHour;
    }
    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Hours Worked  : " + hoursWorked);
        System.out.println("Rate Per Hour : " + ratePerHour);
        System.out.println("Salary        : " + calculateSalary());
    }
}
package OOPs;

import java.util.ArrayList;
import java.util.Scanner;

class EmployeeDriver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();
        int ch;

        do {
            System.out.println("1. Add temporary employee");
            System.out.println("2. Add permanent employee");
            System.out.println("3. Calculate salary");
            System.out.println("4. Display details");
            System.out.println("5. Search employee by empId");
            System.out.println("6. Update employee salary details");
            System.out.println("7. exit");
            System.out.print("Enter your choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    boolean exists = false;
                    for (Employee emp : employees) {
                        if (emp.empId == id) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Employee ID already exists!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Hours Worked: ");
                    int hoursWorked = sc.nextInt();

                    System.out.print("Enter Rate Per Hour: ");
                    double ratePerHour = sc.nextDouble();

                    employees.add(new TemperoryEmployee(id, name, hoursWorked, ratePerHour));
                    System.out.println("Temporary Employee added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();

                    boolean exist = false;
                    for (Employee emp : employees) {
                        if (emp.empId == pid) {
                            exist = true;
                            break;
                        }
                    }

                    if (exist) {
                        System.out.println("Employee ID already exists!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Enter Basic Salary: ");
                    double basicSalary = sc.nextDouble();

                    System.out.print("Enter Bonus: ");
                    double bonus = sc.nextDouble();

                    employees.add(new PermanentEmployee(pid, pname, basicSalary, bonus));
                    System.out.println("Permanent Employee added successfully!");
                    break;

                case 3:     
                        for (Employee emp : employees) {
                            System.out.println("Emp ID: " + emp.empId +
                                    ", Name: " + emp.name +
                                    ", Salary: " + emp.calculateSalary());
                        }
                    break;

                case 4:
                        for (Employee emp : employees) {
                            emp.displayDetails();
                        }
                    
                    break;

                case 5:
                    System.out.print("Enter Employee ID to search: ");
                    int searchId = sc.nextInt();

                    Employee found = null;
                    for (Employee emp : employees) {
                        if (emp.empId == searchId) {
                            found = emp;
                            break;
                        }
                    }

                    if (found == null) {
                        System.out.println("Employee not found!");
                    } else {
                        System.out.println("Employee found!");
                        found.displayDetails();
                    }
                    break;

                case 6:
                    System.out.print("Enter Employee ID to update: ");
                    int updateId = sc.nextInt();

                    Employee updateEmp = null;
                    for (Employee emp : employees) {
                        if (emp.empId == updateId) {
                            updateEmp = emp;
                            break;
                        }
                    }

                    if (updateEmp == null) {
                        System.out.println("Employee not found!");
                    } else if (updateEmp instanceof TemperoryEmployee) {
                        TemperoryEmployee temp = (TemperoryEmployee) updateEmp;

                        System.out.print("Enter New Hours Worked: ");
                        temp.hoursWorked = sc.nextInt();

                        System.out.print("Enter New Rate Per Hour: ");
                        temp.ratePerHour = sc.nextDouble();

                        System.out.println("Temporary Employee salary details updated successfully!");
                    } else if (updateEmp instanceof PermanentEmployee) {
                        PermanentEmployee perm = (PermanentEmployee) updateEmp;

                        System.out.print("Enter New Basic Salary: ");
                        perm.basicSalary = sc.nextDouble();

                        System.out.print("Enter New Bonus: ");
                        perm.bonus = sc.nextDouble();

                        System.out.println("Permanent Employee salary details updated successfully!");
                    }
                    break;

                case 7:
                    break;

                 }

        } while (ch != 7);
        sc.close();
    }
}
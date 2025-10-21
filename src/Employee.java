// Name: Mavis Phaphol
// Class: CS 3305/Section 3
// Term:  2025 Spring
// Instructor: Umama Tasnim
// Assignment: 2
public class Employee {
    int employeeID;
    String name;
    String position;
    double salary;

    public Employee(int employeeID, String name, String position, double salary) { //Constructor
        this.employeeID = employeeID;
        this.name = name;
        this.position = position;
        this.salary = salary;
    }
    public int getEmployeeID() { //Getter for employee ID
        return employeeID;
    }
    public String getEmployeeName() { //Getter for employee name
        return name;
    }
    public String getEmployeePosition() { //Getter for employee position
        return position;
    }
    public double getEmployeeSalary() { //Getter for employee salary
        return salary;
    }

    //toString
    @Override
    public String toString() { //This will be used in displayEmployees() method
        return "\n[Displaying Employees]" +
                "\nEmployee ID: "+ employeeID+
                "\nEmployee Name: "+ name+
                "\nEmployee Position: "+ position+
                "\nEmployee Salary: "+ salary +"\n"; //Last \n will leave space between displaying employee and the loop
    }
}

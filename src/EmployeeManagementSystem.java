// Name: Mavis Phaphol
// Class: CS 3305/Section 3
// Term:  2025 Spring
// Instructor: Umama Tasnim
// Assignment: 2
import java.util.*;
public class EmployeeManagementSystem {/*
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int options = 0;
        EmployeeLinkedList linkedList= new EmployeeLinkedList();
        System.out.println("[Employee Management System]");
        while (options!=4){
            System.out.println("Choose 1 Option:\n1. Add an Employee\n2. Delete an Employee\n3. Display all Employees\n" +
                    "4. Exit Program"); //This will print all the 4 options
            System.out.print("Enter option: ");
            options = scanner.nextInt(); //This will store the option the user chooses
            if(options==1){ //This adds an employee to the EmployeeLinkedList
                int id=0;
                int newID;
                int existingID=-1;
                Boolean execute=true;
                while(execute){ //Checks if ID is unique and nonnegative
                    System.out.print("Enter Employee ID: ");
                    newID = scanner.nextInt();
                    if(newID>=0){
                        if(newID==existingID){
                            System.out.println("Employee ID already exists. Please enter a new Employee ID.");
                        }
                        else{
                            id=newID;
                            existingID=id;
                            execute=false;
                        }
                    }
                    else{
                        System.out.println("Please enter a non-negative integer.");
                    }
                }
                scanner.nextLine(); //To ensure the scanner does not take any unnecessary inputs for name
                System.out.print("Enter Employee Name: ");
                String name = scanner.nextLine();
                System.out.print("Enter Employee Position: ");
                String position = scanner.nextLine();
                System.out.print("Enter Employee Salary: $");
                double salary = scanner.nextDouble();
                linkedList.addEmployee(new Employee(id,name,position,salary)); //This adds a new Employee object to the EmployeeLinkedList
                System.out.println("Employee Added.");
                System.out.println("");
                scanner.nextLine();
            }
            else if(options==2){ //This deletes an employee from the EmployeeLinkedList
                System.out.print("Enter Employee ID to delete: ");
                int ID = scanner.nextInt();
                linkedList.deleteEmployee(ID); //This deletes the Employee object with the ID from the EmployeeLinkedList
                System.out.println("Employee Deleted.");
                System.out.println("");
                scanner.nextLine();
            }
            else if(options==3){ //This displays all the employees in the EmployeeLinkedList
                linkedList.displayEmployees();
            }
        }
        System.out.println("[Exiting Employee Management System]");
    }
*/}


//Testing Inputs (Designed for output)               Output Checks ([Display Employees])
// Employee ID: 1000                               Add an employee function works correctly
// Employee Name: John Doe                         Display employees is working correctly, matching information
// Employee Position: Software Developer             on the left
// Employee Salary: $95,000.50                     Exiting the program is working correctly
//                                                 There were little problems with deleting certain employees
// Employee ID: 1001                                 but found a solution, which was the scanner not correctly
// Employee Name: Jane Doe                           taking the inputs after scanning prior inputs
// Employee Position: Chief of Surgery             Non-negative check: Functioning
// Employee Salary: $235,000                       Uniqueness: not quite there